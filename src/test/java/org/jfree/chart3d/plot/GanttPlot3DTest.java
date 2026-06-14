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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.jfree.chart3d.TestUtils;

import java.awt.Color;
import java.util.Date;
import org.jfree.chart3d.axis.DateAxis3D;
import org.jfree.chart3d.axis.NumberAxis3D;
import org.jfree.chart3d.axis.ValueAxis3D;
import org.jfree.chart3d.data.Range;
import org.jfree.chart3d.data.gantt.GanttDataItem;
import org.jfree.chart3d.data.gantt.GanttDataset;
import org.jfree.chart3d.data.gantt.StandardGanttDataset;
import org.jfree.chart3d.data.gantt.TaskStatus;
import org.jfree.chart3d.legend.LegendItemInfo;
import org.jfree.chart3d.renderer.gantt.GanttRenderer;
import org.jfree.chart3d.renderer.gantt.StandardGanttRenderer;

public class GanttPlot3DTest {

    private GanttPlot3D createSamplePlot() {
        StandardGanttDataset<String> dataset = new StandardGanttDataset<>();
        dataset.addResource("Resource 1");
        dataset.addResource("Resource 2");
        
        Date start1 = new Date(1000000000L);
        Date end1 = new Date(2000000000L);
        Date start2 = new Date(1500000000L);
        Date end2 = new Date(3000000000L);
        
        dataset.addTask("Resource 1", new GanttDataItem("task1", "Task 1", start1, end1, 0.5, TaskStatus.IN_PROGRESS));
        dataset.addTask("Resource 2", new GanttDataItem("task2", "Task 2", start2, end2, 0.3, TaskStatus.NOT_STARTED));
        
        ValueAxis3D xAxis = new DateAxis3D("Date");
        ValueAxis3D yAxis = new NumberAxis3D("Progress", new Range(0.0, 1.0));
        ValueAxis3D zAxis = new NumberAxis3D("Resources");
        
        GanttRenderer renderer = new StandardGanttRenderer();
        
        return new GanttPlot3D(dataset, renderer, xAxis, yAxis, zAxis);
    }

    @Test
    public void testConstructor() {
        GanttPlot3D plot = createSamplePlot();
        assertNotNull(plot.getDataset());
        assertNotNull(plot.getRenderer());
        assertNotNull(plot.getXAxis());
        assertNotNull(plot.getYAxis());
        assertNotNull(plot.getZAxis());
    }

    @Test
    public void testGridlinesVisible() {
        GanttPlot3D plot = createSamplePlot();
        assertTrue(plot.isGridlinesVisibleX());
        assertTrue(plot.isGridlinesVisibleY());
        assertTrue(plot.isGridlinesVisibleZ());
        
        plot.setGridlinesVisibleX(false);
        assertFalse(plot.isGridlinesVisibleX());
        
        plot.setGridlinesVisibleY(false);
        assertFalse(plot.isGridlinesVisibleY());
        
        plot.setGridlinesVisibleZ(false);
        assertFalse(plot.isGridlinesVisibleZ());
    }

    @Test
    public void testGridlinePaint() {
        GanttPlot3D plot = createSamplePlot();
        assertEquals(Color.WHITE, plot.getGridlinePaintX());
        assertEquals(Color.WHITE, plot.getGridlinePaintY());
        assertEquals(Color.WHITE, plot.getGridlinePaintZ());
        
        plot.setGridlinePaintX(Color.RED);
        assertEquals(Color.RED, plot.getGridlinePaintX());
        
        plot.setGridlinePaintY(Color.BLUE);
        assertEquals(Color.BLUE, plot.getGridlinePaintY());
        
        plot.setGridlinePaintZ(Color.GREEN);
        assertEquals(Color.GREEN, plot.getGridlinePaintZ());
    }

    @Test
    public void testGetLegendInfo() {
        GanttPlot3D plot = createSamplePlot();
        java.util.List<LegendItemInfo> legendInfo = plot.getLegendInfo();
        assertEquals(5, legendInfo.size());
    }

    @Test
    public void testSetDataset() {
        GanttPlot3D plot = createSamplePlot();
        StandardGanttDataset<String> newDataset = new StandardGanttDataset<>();
        newDataset.addResource("New Resource");
        plot.setDataset(newDataset);
        assertEquals(newDataset, plot.getDataset());
    }

    @Test
    public void testSetRenderer() {
        GanttPlot3D plot = createSamplePlot();
        GanttRenderer newRenderer = new StandardGanttRenderer();
        plot.setRenderer(newRenderer);
        assertEquals(newRenderer, plot.getRenderer());
    }

    @Test
    public void testSetXAxis() {
        GanttPlot3D plot = createSamplePlot();
        ValueAxis3D newAxis = new DateAxis3D("New X Axis");
        plot.setXAxis(newAxis);
        assertEquals(newAxis, plot.getXAxis());
    }

    @Test
    public void testSetYAxis() {
        GanttPlot3D plot = createSamplePlot();
        ValueAxis3D newAxis = new NumberAxis3D("New Y Axis");
        plot.setYAxis(newAxis);
        assertEquals(newAxis, plot.getYAxis());
    }

    @Test
    public void testSetZAxis() {
        GanttPlot3D plot = createSamplePlot();
        ValueAxis3D newAxis = new NumberAxis3D("New Z Axis");
        plot.setZAxis(newAxis);
        assertEquals(newAxis, plot.getZAxis());
    }

    @Test
    public void testEquals() {
        GanttPlot3D plot1 = createSamplePlot();
        GanttPlot3D plot2 = createSamplePlot();
        assertTrue(plot1.equals(plot2));
        assertFalse(plot1.equals(null));
        
        plot1.setGridlinesVisibleX(false);
        assertFalse(plot1.equals(plot2));
        plot2.setGridlinesVisibleX(false);
        assertTrue(plot1.equals(plot2));
    }

    @Test
    public void testSerialization() {
        GanttPlot3D plot1 = createSamplePlot();
        GanttPlot3D plot2 = (GanttPlot3D) TestUtils.serialized(plot1);
        assertTrue(plot1.equals(plot2));
    }
}
