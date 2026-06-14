/* ===========================================================
 * Orson Charts : a 3D chart library for the Java(tm) platform
 * ===========================================================
 * 
 * (C)opyright 2013-present, by David Gilbert.  All rights reserved.
 * 
 * https://github.com/jfree/orson-charts
 * 
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 * 
 * [Oracle and Java are registered trademarks of Oracle and/or its affiliates. 
 * Other names may be trademarks of their respective owners.]
 * 
 * If you do not wish to be bound by the terms of the GPL, an alternative
 * license is available to sponsors (higher tiers only) of the JFree projects.
 * For details, please see visit:
 *
 * https://github.com/sponsors/jfree
 * 
 */

package org.jfree.chart3d.renderer.gantt;

import java.awt.Color;
import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.jfree.chart3d.axis.Axis3D;
import org.jfree.chart3d.data.Range;
import org.jfree.chart3d.data.gantt.GanttDataItem;
import org.jfree.chart3d.data.gantt.GanttDataset;
import org.jfree.chart3d.data.gantt.TaskDependency;
import org.jfree.chart3d.graphics3d.Dimension3D;
import org.jfree.chart3d.graphics3d.LineObject3D;
import org.jfree.chart3d.graphics3d.Object3D;
import org.jfree.chart3d.graphics3d.Point3D;
import org.jfree.chart3d.graphics3d.World;
import org.jfree.chart3d.internal.ObjectUtils;
import org.jfree.chart3d.plot.GanttPlot3D;

/**
 * A renderer for 3D Gantt charts. This renderer creates:
 * <ul>
 *   <li>3D bars representing tasks, with height indicating progress</li>
 *   <li>Diamond-shaped octahedrons representing milestones</li>
 *   <li>3D arrow lines representing task dependencies</li>
 * </ul>
 * <br><br>
 * NOTE: This class is serializable, but the serialization format is subject 
 * to change in future releases and should not be relied upon for persisting 
 * instances of this class. 
 */
@SuppressWarnings("serial")
public class StandardGanttRenderer extends AbstractGanttRenderer 
        implements GanttRenderer, Serializable {

    private boolean progressVisible;

    public StandardGanttRenderer() {
        super();
        this.progressVisible = true;
    }

    public boolean isProgressVisible() {
        return this.progressVisible;
    }

    public void setProgressVisible(boolean visible) {
        this.progressVisible = visible;
        fireChangeEvent(true);
    }

    @Override
    public void composeAll(GanttPlot3D plot, World world, Dimension3D dimensions,
            double xOffset, double yOffset, double zOffset) {

        GanttDataset<?> dataset = plot.getDataset();
        Axis3D xAxis = plot.getXAxis();
        Axis3D yAxis = plot.getYAxis();
        Axis3D zAxis = plot.getZAxis();

        Map<Comparable<?>, Point3D> taskPositions = new HashMap<>();

        int resourceCount = dataset.getResourceCount();
        for (int resourceIndex = 0; resourceIndex < resourceCount; resourceIndex++) {
            int taskCount = dataset.getTaskCount(resourceIndex);
            for (int taskIndex = 0; taskIndex < taskCount; taskIndex++) {
                GanttDataItem item = dataset.getTask(resourceIndex, taskIndex);

                double zValue = resourceIndex;
                double wz = zAxis.translateToWorld(zValue, dimensions.getDepth()) + zOffset;

                if (item.isMilestone()) {
                    composeMilestone(item, xAxis, yAxis, dimensions, 
                            xOffset, yOffset, wz, world, resourceIndex, taskIndex);
                } else {
                    composeTaskBar(item, xAxis, yAxis, dimensions, 
                            xOffset, yOffset, wz, world, resourceIndex, taskIndex);
                }

                Date refDate = item.isMilestone() ? item.getStartTime() : item.getEndTime();
                double wx = xAxis.translateToWorld(refDate.getTime(), dimensions.getWidth()) + xOffset;
                double wy = yAxis.translateToWorld(item.getProgress(), dimensions.getHeight()) + yOffset;
                taskPositions.put(item.getTaskKey(), new Point3D(wx, wy, wz));
            }
        }

        if (isDependenciesVisible()) {
            composeDependencies(dataset, taskPositions, world);
        }
    }

    private void composeTaskBar(GanttDataItem item, Axis3D xAxis, Axis3D yAxis,
            Dimension3D dimensions, double xOffset, double yOffset, double wz,
            World world, int resourceIndex, int taskIndex) {

        double startTime = item.getStartTime().getTime();
        double endTime = item.getEndTime().getTime();
        double progress = Math.max(0.0, Math.min(1.0, item.getProgress()));

        double wxStart = xAxis.translateToWorld(startTime, dimensions.getWidth());
        double wxEnd = xAxis.translateToWorld(endTime, dimensions.getWidth());
        double barWidth = Math.abs(wxEnd - wxStart);
        double wxCenter = (wxStart + wxEnd) / 2.0 + xOffset;

        double wyZero = yAxis.translateToWorld(0.0, dimensions.getHeight()) + yOffset;
        double wyTop = yAxis.translateToWorld(1.0, dimensions.getHeight()) + yOffset;
        double wyProgress = yAxis.translateToWorld(progress, dimensions.getHeight()) + yOffset;

        Color barColor = getColorSource().getColor(resourceIndex, taskIndex, item);
        Color darkerColor = darker(barColor);

        double barXWidth = getBarXWidth();
        double barZWidth = getBarZWidth();
        double xDelta = barXWidth / 2.0;
        double zDelta = barZWidth / 2.0;

        double wx0 = xAxis.translateToWorld(startTime, dimensions.getWidth()) + xOffset;
        double wx1 = xAxis.translateToWorld(endTime, dimensions.getWidth()) + xOffset;
        double wz0 = wz - zDelta;
        double wz1 = wz + zDelta;

        if (this.progressVisible && progress > 0.0 && progress < 1.0) {
            double progressX = xAxis.translateToWorld(
                    startTime + (endTime - startTime) * progress, dimensions.getWidth()) + xOffset;
            
            Object3D completedBar = Object3D.createBar(
                    progressX - wx0, wz1 - wz0,
                    (wx0 + progressX) / 2.0, wyTop,
                    (wz0 + wz1) / 2.0, wyZero,
                    barColor, darkerColor, barColor, false);
            completedBar.setProperty(Object3D.ITEM_KEY, item.getTaskKey());
            completedBar.setProperty(Object3D.CLASS_KEY, "gantt.task.completed");
            world.add(completedBar);

            Object3D remainingBar = Object3D.createBar(
                    wx1 - progressX, wz1 - wz0,
                    (progressX + wx1) / 2.0, wyProgress,
                    (wz0 + wz1) / 2.0, wyZero,
                    lighter(barColor), darkerColor, lighter(barColor), false);
            remainingBar.setProperty(Object3D.ITEM_KEY, item.getTaskKey());
            remainingBar.setProperty(Object3D.CLASS_KEY, "gantt.task.remaining");
            world.add(remainingBar);
        } else {
            double yTop = progress >= 1.0 ? wyTop : wyProgress;
            Object3D bar = Object3D.createBar(
                    wx1 - wx0, wz1 - wz0,
                    (wx0 + wx1) / 2.0, yTop,
                    (wz0 + wz1) / 2.0, wyZero,
                    barColor, darkerColor, barColor, false);
            bar.setProperty(Object3D.ITEM_KEY, item.getTaskKey());
            bar.setProperty(Object3D.CLASS_KEY, "gantt.task");
            world.add(bar);
        }
    }

    private void composeMilestone(GanttDataItem item, Axis3D xAxis, Axis3D yAxis,
            Dimension3D dimensions, double xOffset, double yOffset, double wz,
            World world, int resourceIndex, int taskIndex) {

        double dateTime = item.getStartTime().getTime();
        double wx = xAxis.translateToWorld(dateTime, dimensions.getWidth()) + xOffset;
        double wy = yAxis.translateToWorld(item.getProgress(), dimensions.getHeight()) + yOffset;

        Color color = getColorSource().getColor(resourceIndex, taskIndex, item);
        double size = getMilestoneSize();

        Object3D milestone = Object3D.createOctahedron(size, wx, wy, wz, color);
        milestone.setProperty(Object3D.ITEM_KEY, item.getTaskKey());
        milestone.setProperty(Object3D.CLASS_KEY, "gantt.milestone");
        world.add(milestone);
    }

    private void composeDependencies(GanttDataset<?> dataset, 
            Map<Comparable<?>, Point3D> taskPositions, World world) {

        Color lineColor = getDependencyLineColor();

        for (TaskDependency dependency : dataset.getDependencies()) {
            Point3D fromPos = taskPositions.get(dependency.getPredecessorTaskKey());
            Point3D toPos = taskPositions.get(dependency.getSuccessorTaskKey());

            if (fromPos != null && toPos != null) {
                double x0 = fromPos.getX();
                double y0 = fromPos.getY();
                double z0 = fromPos.getZ();
                double x1 = toPos.getX();
                double y1 = toPos.getY();
                double z1 = toPos.getZ();

                double dx = x1 - x0;
                double dy = y1 - y0;
                double dz = z1 - z0;
                double length = Math.sqrt(dx * dx + dy * dy + dz * dz);

                if (length > 0.1) {
                    double nx = dx / length;
                    double ny = dy / length;
                    double nz = dz / length;

                    double arrowLength = Math.min(0.5, length * 0.15);
                    double arrowX = x1 - nx * arrowLength;
                    double arrowY = y1 - ny * arrowLength;
                    double arrowZ = z1 - nz * arrowLength;

                    LineObject3D line = new LineObject3D(
                            (float) x0, (float) y0, (float) z0,
                            (float) arrowX, (float) arrowY, (float) arrowZ,
                            lineColor);
                    line.setProperty(Object3D.CLASS_KEY, "gantt.dependency.line");
                    world.add(line);

                    createArrowHead(arrowX, arrowY, arrowZ, x1, y1, z1, lineColor, world);
                }
            }
        }
    }

    private void createArrowHead(double x0, double y0, double z0, 
            double x1, double y1, double z1, Color color, World world) {

        double dx = x1 - x0;
        double dy = y1 - y0;
        double dz = z1 - z0;
        double length = Math.sqrt(dx * dx + dy * dy + dz * dz);

        if (length < 0.001) {
            return;
        }

        double nx = dx / length;
        double ny = dy / length;
        double nz = dz / length;

        double perpX, perpY, perpZ;
        if (Math.abs(nx) < 0.9) {
            perpX = 0; perpY = nz; perpZ = -ny;
        } else {
            perpX = -nz; perpY = 0; perpZ = nx;
        }
        double perpLen = Math.sqrt(perpX * perpX + perpY * perpY + perpZ * perpZ);
        perpX /= perpLen; perpY /= perpLen; perpZ /= perpLen;

        double perp2X = ny * perpZ - nz * perpY;
        double perp2Y = nz * perpX - nx * perpZ;
        double perp2Z = nx * perpY - ny * perpX;

        double headSize = 0.3;
        double baseX = x1 - nx * headSize;
        double baseY = y1 - ny * headSize;
        double baseZ = z1 - nz * headSize;

        double p1x = baseX + perpX * headSize * 0.5;
        double p1y = baseY + perpY * headSize * 0.5;
        double p1z = baseZ + perpZ * headSize * 0.5;

        double p2x = baseX - perpX * headSize * 0.5;
        double p2y = baseY - perpY * headSize * 0.5;
        double p2z = baseZ - perpZ * headSize * 0.5;

        double p3x = baseX + perp2X * headSize * 0.5;
        double p3y = baseY + perp2Y * headSize * 0.5;
        double p3z = baseZ + perp2Z * headSize * 0.5;

        double p4x = baseX - perp2X * headSize * 0.5;
        double p4y = baseY - perp2Y * headSize * 0.5;
        double p4z = baseZ - perp2Z * headSize * 0.5;

        LineObject3D l1 = new LineObject3D(
                (float) p1x, (float) p1y, (float) p1z,
                (float) x1, (float) y1, (float) z1, color);
        l1.setProperty(Object3D.CLASS_KEY, "gantt.dependency.arrow");
        world.add(l1);

        LineObject3D l2 = new LineObject3D(
                (float) p2x, (float) p2y, (float) p2z,
                (float) x1, (float) y1, (float) z1, color);
        l2.setProperty(Object3D.CLASS_KEY, "gantt.dependency.arrow");
        world.add(l2);

        LineObject3D l3 = new LineObject3D(
                (float) p3x, (float) p3y, (float) p3z,
                (float) x1, (float) y1, (float) z1, color);
        l3.setProperty(Object3D.CLASS_KEY, "gantt.dependency.arrow");
        world.add(l3);

        LineObject3D l4 = new LineObject3D(
                (float) p4x, (float) p4y, (float) p4z,
                (float) x1, (float) y1, (float) z1, color);
        l4.setProperty(Object3D.CLASS_KEY, "gantt.dependency.arrow");
        world.add(l4);
    }

    private Color darker(Color color) {
        return new Color(
                Math.max((int) (color.getRed() * 0.7), 0),
                Math.max((int) (color.getGreen() * 0.7), 0),
                Math.max((int) (color.getBlue() * 0.7), 0));
    }

    private Color lighter(Color color) {
        return new Color(
                Math.min((int) (color.getRed() * 1.2 + 30), 255),
                Math.min((int) (color.getGreen() * 1.2 + 30), 255),
                Math.min((int) (color.getBlue() * 1.2 + 30), 255));
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StandardGanttRenderer)) {
            return false;
        }
        StandardGanttRenderer that = (StandardGanttRenderer) obj;
        if (this.progressVisible != that.progressVisible) {
            return false;
        }
        return super.equals(obj);
    }

}
