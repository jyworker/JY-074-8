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
import org.jfree.chart3d.data.Range;
import org.jfree.chart3d.data.gantt.GanttDataset;
import org.jfree.chart3d.graphics3d.Dimension3D;
import org.jfree.chart3d.graphics3d.World;
import org.jfree.chart3d.internal.Args;
import org.jfree.chart3d.internal.ObjectUtils;
import org.jfree.chart3d.plot.GanttPlot3D;
import org.jfree.chart3d.renderer.AbstractRenderer3D;
import org.jfree.chart3d.renderer.ComposeType;
import org.jfree.chart3d.renderer.Renderer3DChangeEvent;

/**
 * An abstract base class that can be used to create new {@link GanttRenderer}
 * subclasses.
 */
public class AbstractGanttRenderer extends AbstractRenderer3D 
        implements GanttRenderer {

    private GanttPlot3D plot;
  
    private GanttColorSource colorSource;
    
    private double barXWidth;
    
    private double barZWidth;
    
    private boolean milestonesVisible;
    
    private boolean dependenciesVisible;
    
    private Color dependencyLineColor;
    
    private double milestoneSize;

    protected AbstractGanttRenderer() {
        this.colorSource = new StandardGanttColorSource();
        this.barXWidth = 0.8;
        this.barZWidth = 0.6;
        this.milestonesVisible = true;
        this.dependenciesVisible = true;
        this.dependencyLineColor = Color.GRAY;
        this.milestoneSize = 0.5;
    }
  
    @Override
    public GanttPlot3D getPlot() {
        return this.plot;
    }
  
    @Override
    public void setPlot(GanttPlot3D plot) {
        this.plot = plot;
    }

    @Override
    public GanttColorSource getColorSource() {
        return this.colorSource;
    }
    
    @Override
    public void setColorSource(GanttColorSource colorSource) {
        Args.nullNotPermitted(colorSource, "colorSource");
        this.colorSource = colorSource;
        fireChangeEvent(true);
    }
  
    @Override
    public void setColors(Color... colors) {
        // For Gantt charts, colors are typically determined by status
        fireChangeEvent(true);
    }
    
    public double getBarXWidth() {
        return this.barXWidth;
    }
    
    public void setBarXWidth(double width) {
        this.barXWidth = width;
        fireChangeEvent(true);
    }
    
    public double getBarZWidth() {
        return this.barZWidth;
    }
    
    public void setBarZWidth(double width) {
        this.barZWidth = width;
        fireChangeEvent(true);
    }
    
    public boolean isMilestonesVisible() {
        return this.milestonesVisible;
    }
    
    public void setMilestonesVisible(boolean visible) {
        this.milestonesVisible = visible;
        fireChangeEvent(true);
    }
    
    public boolean isDependenciesVisible() {
        return this.dependenciesVisible;
    }
    
    public void setDependenciesVisible(boolean visible) {
        this.dependenciesVisible = visible;
        fireChangeEvent(true);
    }
    
    public Color getDependencyLineColor() {
        return this.dependencyLineColor;
    }
    
    public void setDependencyLineColor(Color color) {
        Args.nullNotPermitted(color, "color");
        this.dependencyLineColor = color;
        fireChangeEvent(true);
    }
    
    public double getMilestoneSize() {
        return this.milestoneSize;
    }
    
    public void setMilestoneSize(double size) {
        this.milestoneSize = size;
        fireChangeEvent(true);
    }

    @Override
    public ComposeType getComposeType() {
        return ComposeType.ALL;
    }
    
    @Override
    public Range findXRange(GanttDataset<?> dataset) {
        if (dataset.getMinStartTime() == null) {
            return null;
        }
        double min = dataset.getMinStartTime().getTime();
        double max = dataset.getMaxEndTime().getTime();
        if (min == max) {
            max = min + 1.0;
        }
        return new Range(min, max);
    }
    
    @Override
    public Range findYRange(GanttDataset<?> dataset) {
        return new Range(0.0, 1.0);
    }
    
    @Override
    public Range findZRange(GanttDataset<?> dataset) {
        int count = dataset.getResourceCount();
        if (count == 0) {
            return null;
        }
        return new Range(-0.5, count - 0.5);
    }
    
    @Override
    public void composeTask(GanttDataset<?> dataset, int resourceIndex, 
            int taskIndex, World world, Dimension3D dimensions, 
            double xOffset, double yOffset, double zOffset) {
        // Default implementation does nothing
    }

    @Override
    public void composeAll(GanttPlot3D plot, World world, Dimension3D dimensions,
            double xOffset, double yOffset, double zOffset) {
        // Default implementation does nothing
    }
    
    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractGanttRenderer)) {
            return false;
        }
        AbstractGanttRenderer that = (AbstractGanttRenderer) obj;
        if (this.barXWidth != that.barXWidth) {
            return false;
        }
        if (this.barZWidth != that.barZWidth) {
            return false;
        }
        if (this.milestonesVisible != that.milestonesVisible) {
            return false;
        }
        if (this.dependenciesVisible != that.dependenciesVisible) {
            return false;
        }
        if (this.milestoneSize != that.milestoneSize) {
            return false;
        }
        if (!ObjectUtils.equals(this.dependencyLineColor, that.dependencyLineColor)) {
            return false;
        }
        if (!this.colorSource.equals(that.colorSource)) {
            return false;
        }
        return super.equals(obj);
    }
}
