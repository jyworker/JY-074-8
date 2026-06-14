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

package org.jfree.chart3d.plot;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Paint;
import java.awt.Stroke;
import java.io.Serializable;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import org.jfree.chart3d.ChartElementVisitor;
import org.jfree.chart3d.axis.Axis3DChangeEvent;
import org.jfree.chart3d.axis.Axis3DChangeListener;
import org.jfree.chart3d.axis.ValueAxis3D;
import org.jfree.chart3d.data.Dataset3DChangeEvent;
import org.jfree.chart3d.data.Dataset3DChangeListener;
import org.jfree.chart3d.data.ItemKey;
import org.jfree.chart3d.data.gantt.GanttDataset;
import org.jfree.chart3d.data.gantt.TaskStatus;
import org.jfree.chart3d.graphics3d.Dimension3D;
import org.jfree.chart3d.graphics3d.World;
import org.jfree.chart3d.internal.Args;
import org.jfree.chart3d.internal.ObjectUtils;
import org.jfree.chart3d.internal.SerialUtils;
import org.jfree.chart3d.label.StandardXYZLabelGenerator;
import org.jfree.chart3d.label.XYZLabelGenerator;
import org.jfree.chart3d.legend.LegendItemInfo;
import org.jfree.chart3d.legend.StandardLegendItemInfo;
import org.jfree.chart3d.renderer.ComposeType;
import org.jfree.chart3d.renderer.Renderer3DChangeEvent;
import org.jfree.chart3d.renderer.Renderer3DChangeListener;
import org.jfree.chart3d.renderer.gantt.GanttRenderer;

/**
 * A 3D plot for displaying Gantt chart data. The plot has three axes:
 * <ul>
 *   <li>X-axis: a date/time axis ({@link ValueAxis3D} typically using 
 *       {@code DateAxis3D})</li>
 *   <li>Y-axis: a value axis representing progress percentage or 
 *       resource usage</li>
 *   <li>Z-axis: a value axis representing tasks or resources (using indices)</li>
 * </ul>
 * <br><br>
 * NOTE: This class is serializable, but the serialization format is subject 
 * to change in future releases and should not be relied upon for persisting 
 * instances of this class. 
 */
@SuppressWarnings("serial")
public class GanttPlot3D extends AbstractPlot3D 
        implements Dataset3DChangeListener, Axis3DChangeListener, 
        Renderer3DChangeListener, Serializable {

    private static final Stroke DEFAULT_GRIDLINE_STROKE = new BasicStroke(0.5f, 
            BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 1f, 
            new float[] { 3f, 3f }, 0f);

    private GanttDataset<?> dataset;

    private GanttRenderer renderer;
  
    private ValueAxis3D xAxis;

    private ValueAxis3D yAxis;
  
    private ValueAxis3D zAxis;
    
    private boolean gridlinesVisibleX;
    
    private transient Paint gridlinePaintX;

    private transient Stroke gridlineStrokeX;
    
    private boolean gridlinesVisibleY;

    private transient Paint gridlinePaintY;
    
    private transient Stroke gridlineStrokeY;
    
    private boolean gridlinesVisibleZ;

    private transient Paint gridlinePaintZ;

    private transient Stroke gridlineStrokeZ;

    private XYZLabelGenerator legendLabelGenerator;

    /**
     * Creates a new Gantt plot with the specified dataset, renderer and axes.
     * 
     * @param dataset  the dataset ({@code null} not permitted).
     * @param renderer  the renderer ({@code null} not permitted).
     * @param xAxis  the x-axis (date axis, {@code null} not permitted).
     * @param yAxis  the y-axis (value axis, {@code null} not permitted).
     * @param zAxis  the z-axis (value axis, {@code null} not permitted).
     */
    public GanttPlot3D(GanttDataset<?> dataset, GanttRenderer renderer, 
            ValueAxis3D xAxis, ValueAxis3D yAxis, ValueAxis3D zAxis) {
        Args.nullNotPermitted(dataset, "dataset");
        Args.nullNotPermitted(renderer, "renderer");
        Args.nullNotPermitted(xAxis, "xAxis");
        Args.nullNotPermitted(yAxis, "yAxis");
        Args.nullNotPermitted(zAxis, "zAxis");
        this.dimensions = new Dimension3D(10, 10, 10);
        this.dataset = dataset;
        this.dataset.addChangeListener(this);
        this.renderer = renderer;
        this.renderer.setPlot(this);
        this.renderer.addChangeListener(this);
        this.xAxis = xAxis;
        this.xAxis.addChangeListener(this);
        this.xAxis.configureAsXAxis(null);
        this.zAxis = zAxis;
        this.zAxis.addChangeListener(this);
        this.zAxis.configureAsZAxis(null);
        this.yAxis = yAxis;
        this.yAxis.addChangeListener(this);
        this.yAxis.configureAsYAxis(null);
        this.gridlinesVisibleX = true;
        this.gridlinePaintX = Color.WHITE;
        this.gridlineStrokeX = DEFAULT_GRIDLINE_STROKE;
        this.gridlinesVisibleY = true;
        this.gridlinePaintY = Color.WHITE;
        this.gridlineStrokeY = DEFAULT_GRIDLINE_STROKE;
        this.gridlinesVisibleZ = true;
        this.gridlinePaintZ = Color.WHITE;
        this.gridlineStrokeZ = DEFAULT_GRIDLINE_STROKE;
        this.legendLabelGenerator = new StandardXYZLabelGenerator();
    }
    
    public void setDimensions(Dimension3D dim) {
        Args.nullNotPermitted(dim, "dim");
        this.dimensions = dim;
        fireChangeEvent(true);
    }

    public GanttDataset<?> getDataset() {
        return this.dataset;
    }

    public void setDataset(GanttDataset<?> dataset) {
        Args.nullNotPermitted(dataset, "dataset");
        this.dataset.removeChangeListener(this);
        this.dataset = dataset;
        this.dataset.addChangeListener(this);
        fireChangeEvent(true);
    }

    public ValueAxis3D getXAxis() {
        return this.xAxis;
    }

    public void setXAxis(ValueAxis3D xAxis) {
        Args.nullNotPermitted(xAxis, "xAxis");
        this.xAxis.removeChangeListener(this);
        xAxis.configureAsXAxis(null);
        xAxis.addChangeListener(this);
        this.xAxis = xAxis;
        fireChangeEvent(true);
    }

    public ValueAxis3D getYAxis() {
        return this.yAxis;
    }

    public void setYAxis(ValueAxis3D yAxis) {
        Args.nullNotPermitted(yAxis, "yAxis");
        this.yAxis.removeChangeListener(this);
        yAxis.configureAsYAxis(null);
        yAxis.addChangeListener(this);
        this.yAxis = yAxis;
        fireChangeEvent(true);
    }
    
    public ValueAxis3D getZAxis() {
        return this.zAxis;
    }

    public void setZAxis(ValueAxis3D zAxis) {
        Args.nullNotPermitted(zAxis, "zAxis");
        this.zAxis.removeChangeListener(this);
        zAxis.configureAsZAxis(null);
        zAxis.addChangeListener(this);
        this.zAxis = zAxis;
        fireChangeEvent(true);
    }
    
    public GanttRenderer getRenderer() {
        return this.renderer;
    }

    public void setRenderer(GanttRenderer renderer) {
        this.renderer.setPlot(null);
        this.renderer.removeChangeListener(this);
        this.renderer = renderer;
        this.renderer.setPlot(this);
        this.renderer.addChangeListener(this);
        fireChangeEvent(true);
    }

    public boolean isGridlinesVisibleX() {
        return this.gridlinesVisibleX;
    }

    public void setGridlinesVisibleX(boolean visible) {
        this.gridlinesVisibleX = visible;
        fireChangeEvent(false);
    }
    
    public Paint getGridlinePaintX() {
        return this.gridlinePaintX;
    }
    
    public void setGridlinePaintX(Paint paint) {
        Args.nullNotPermitted(paint, "paint");
        this.gridlinePaintX = paint;
        fireChangeEvent(false);
    }
    
    public Stroke getGridlineStrokeX() {
        return this.gridlineStrokeX;
    }

    public void setGridlineStrokeX(Stroke stroke) {
        Args.nullNotPermitted(stroke, "stroke");
        this.gridlineStrokeX = stroke;
        fireChangeEvent(false);
    }

    public boolean isGridlinesVisibleY() {
        return this.gridlinesVisibleY;
    }
    
    public void setGridlinesVisibleY(boolean visible) {
        this.gridlinesVisibleY = visible;
        fireChangeEvent(false);
    }

    public Paint getGridlinePaintY() {
        return this.gridlinePaintY;
    }
    
    public void setGridlinePaintY(Paint paint) {
        Args.nullNotPermitted(paint, "paint");
        this.gridlinePaintY = paint;
        fireChangeEvent(false);
    }

    public Stroke getGridlineStrokeY() {
        return this.gridlineStrokeY;
    }
    
    public void setGridlineStrokeY(Stroke stroke) {
        Args.nullNotPermitted(stroke, "stroke");
        this.gridlineStrokeY = stroke;
        fireChangeEvent(false);
    }

    public boolean isGridlinesVisibleZ() {
        return this.gridlinesVisibleZ;
    }
    
    public void setGridlinesVisibleZ(boolean visible) {
        this.gridlinesVisibleZ = visible;
        fireChangeEvent(false);
    }
    
    public Paint getGridlinePaintZ() {
        return this.gridlinePaintZ;
    }    
    
    public void setGridlinePaintZ(Paint paint) {
        Args.nullNotPermitted(paint, "paint");
        this.gridlinePaintZ = paint;
        fireChangeEvent(false);
    }

    public Stroke getGridlineStrokeZ() {
        return this.gridlineStrokeZ;
    }
    
    public void setGridlineStrokeZ(Stroke stroke) {
        Args.nullNotPermitted(stroke, "stroke");
        this.gridlineStrokeZ = stroke;
        fireChangeEvent(false);
    }

    public XYZLabelGenerator getLegendLabelGenerator() {
        return this.legendLabelGenerator;
    }
    
    public void setLegendLabelGenerator(XYZLabelGenerator generator) {
        Args.nullNotPermitted(generator, "generator");
        this.legendLabelGenerator = generator;
        fireChangeEvent(false);
    }
    
    @Override
    public List<LegendItemInfo> getLegendInfo() {
        List<LegendItemInfo> result = new ArrayList<>();
        for (TaskStatus status : TaskStatus.values()) {
            String label = status.name().replace('_', ' ');
            Color color = this.renderer.getColorSource().getLegendColor(status);
            LegendItemInfo info = new StandardLegendItemInfo(status, label, color);
            result.add(info);
        }
        return result;
    }

    @Override
    public void compose(World world, double xOffset, double yOffset, 
            double zOffset) {
        if (this.renderer.getComposeType() == ComposeType.ALL) {
            this.renderer.composeAll(this, world, this.dimensions, xOffset, 
                    yOffset, zOffset);
        } else if (this.renderer.getComposeType() == ComposeType.PER_ITEM) {
            int resourceCount = this.dataset.getResourceCount();
            for (int resource = 0; resource < resourceCount; resource++) {
                int taskCount = this.dataset.getTaskCount(resource);
                for (int task = 0; task < taskCount; task++) {
                    this.renderer.composeTask(this.dataset, resource, task, 
                            world, this.dimensions, xOffset, yOffset, zOffset);
                }
            }
        } else {
            throw new IllegalStateException("ComposeType not expected: " 
                    + this.renderer.getComposeType());
        }
    }

    @Override
    public String generateToolTipText(ItemKey itemKey) {
        return null;
    }

    @Override
    public void receive(ChartElementVisitor visitor) {
        this.xAxis.receive(visitor);
        this.yAxis.receive(visitor);
        this.zAxis.receive(visitor);
        this.renderer.receive(visitor);
        visitor.visit(this);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GanttPlot3D)) {
            return false;
        }
        GanttPlot3D that = (GanttPlot3D) obj;
        if (!this.dimensions.equals(that.dimensions)) {
            return false;
        }
        if (this.gridlinesVisibleX != that.gridlinesVisibleX) {
            return false;
        }
        if (this.gridlinesVisibleY != that.gridlinesVisibleY) {
            return false;
        }
        if (this.gridlinesVisibleZ != that.gridlinesVisibleZ) {
            return false;
        }
        if (!ObjectUtils.equalsPaint(this.gridlinePaintX, that.gridlinePaintX)) {
            return false;
        }
        if (!ObjectUtils.equalsPaint(this.gridlinePaintY, that.gridlinePaintY)) {
            return false;
        }
        if (!ObjectUtils.equalsPaint(this.gridlinePaintZ, that.gridlinePaintZ)) {
            return false;
        }
        if (!this.gridlineStrokeX.equals(that.gridlineStrokeX)) {
            return false;
        }
        if (!this.gridlineStrokeY.equals(that.gridlineStrokeY)) {
            return false;
        }
        if (!this.gridlineStrokeZ.equals(that.gridlineStrokeZ)) {
            return false;
        }
        if (!this.legendLabelGenerator.equals(that.legendLabelGenerator)) {
            return false;
        }
        return super.equals(obj);
    }

    @Override
    public void axisChanged(Axis3DChangeEvent event) {
        if (xAxis == event.getAxis()) {
            xAxis.configureAsXAxis(null);
        } else if (yAxis == event.getAxis()) {
            yAxis.configureAsYAxis(null);
        } else if (zAxis == event.getAxis()) {
            zAxis.configureAsZAxis(null);
        }
        fireChangeEvent(event.requiresWorldUpdate());
    }

    @Override
    public void rendererChanged(Renderer3DChangeEvent event) {
        fireChangeEvent(event.requiresWorldUpdate());
    }

    @Override
    public void datasetChanged(Dataset3DChangeEvent event) {
        super.datasetChanged(event);
    }
    
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        SerialUtils.writePaint(this.gridlinePaintX, stream);
        SerialUtils.writePaint(this.gridlinePaintY, stream);
        SerialUtils.writePaint(this.gridlinePaintZ, stream);
        SerialUtils.writeStroke(this.gridlineStrokeX, stream);
        SerialUtils.writeStroke(this.gridlineStrokeY, stream);
        SerialUtils.writeStroke(this.gridlineStrokeZ, stream);
    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException {
        stream.defaultReadObject();
        this.gridlinePaintX = SerialUtils.readPaint(stream);
        this.gridlinePaintY = SerialUtils.readPaint(stream);
        this.gridlinePaintZ = SerialUtils.readPaint(stream);
        this.gridlineStrokeX = SerialUtils.readStroke(stream);
        this.gridlineStrokeY = SerialUtils.readStroke(stream);
        this.gridlineStrokeZ = SerialUtils.readStroke(stream);
    }
}
