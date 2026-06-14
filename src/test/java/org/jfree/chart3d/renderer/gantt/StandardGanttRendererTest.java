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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.jfree.chart3d.TestUtils;

import java.awt.Color;
import org.jfree.chart3d.data.Range;
import org.jfree.chart3d.data.gantt.GanttDataset;
import org.jfree.chart3d.data.gantt.StandardGanttDataset;

public class StandardGanttRendererTest {

    @Test
    public void testDefaultValues() {
        StandardGanttRenderer renderer = new StandardGanttRenderer();
        
        assertEquals(0.8, renderer.getBarXWidth(), 0.0001);
        assertEquals(0.6, renderer.getBarZWidth(), 0.0001);
        assertTrue(renderer.isMilestonesVisible());
        assertTrue(renderer.isDependenciesVisible());
        assertEquals(Color.GRAY, renderer.getDependencyLineColor());
        assertEquals(0.5, renderer.getMilestoneSize(), 0.0001);
        assertTrue(renderer.isProgressVisible());
    }

    @Test
    public void testSetBarXWidth() {
        StandardGanttRenderer renderer = new StandardGanttRenderer();
        renderer.setBarXWidth(1.5);
        assertEquals(1.5, renderer.getBarXWidth(), 0.0001);
    }

    @Test
    public void testSetBarZWidth() {
        StandardGanttRenderer renderer = new StandardGanttRenderer();
        renderer.setBarZWidth(1.2);
        assertEquals(1.2, renderer.getBarZWidth(), 0.0001);
    }

    @Test
    public void testSetMilestonesVisible() {
        StandardGanttRenderer renderer = new StandardGanttRenderer();
        renderer.setMilestonesVisible(false);
        assertFalse(renderer.isMilestonesVisible());
    }

    @Test
    public void testSetDependenciesVisible() {
        StandardGanttRenderer renderer = new StandardGanttRenderer();
        renderer.setDependenciesVisible(false);
        assertFalse(renderer.isDependenciesVisible());
    }

    @Test
    public void testSetDependencyLineColor() {
        StandardGanttRenderer renderer = new StandardGanttRenderer();
        renderer.setDependencyLineColor(Color.RED);
        assertEquals(Color.RED, renderer.getDependencyLineColor());
    }

    @Test
    public void testSetMilestoneSize() {
        StandardGanttRenderer renderer = new StandardGanttRenderer();
        renderer.setMilestoneSize(0.8);
        assertEquals(0.8, renderer.getMilestoneSize(), 0.0001);
    }

    @Test
    public void testSetProgressVisible() {
        StandardGanttRenderer renderer = new StandardGanttRenderer();
        renderer.setProgressVisible(false);
        assertFalse(renderer.isProgressVisible());
    }

    @Test
    public void testFindXRange() {
        StandardGanttRenderer renderer = new StandardGanttRenderer();
        StandardGanttDataset<String> dataset = new StandardGanttDataset<>();
        dataset.addResource("R1");
        
        GanttDataset<?> ganttDataset = dataset;
        Range range = renderer.findXRange(ganttDataset);
        assertEquals(null, range);
    }

    @Test
    public void testFindYRange() {
        StandardGanttRenderer renderer = new StandardGanttRenderer();
        StandardGanttDataset<String> dataset = new StandardGanttDataset<>();
        dataset.addResource("R1");
        
        GanttDataset<?> ganttDataset = dataset;
        Range range = renderer.findYRange(ganttDataset);
        assertEquals(0.0, range.getMin(), 0.0001);
        assertEquals(1.0, range.getMax(), 0.0001);
    }

    @Test
    public void testFindZRange() {
        StandardGanttRenderer renderer = new StandardGanttRenderer();
        StandardGanttDataset<String> dataset = new StandardGanttDataset<>();
        dataset.addResource("R1");
        dataset.addResource("R2");
        
        GanttDataset<?> ganttDataset = dataset;
        Range range = renderer.findZRange(ganttDataset);
        assertEquals(-0.5, range.getMin(), 0.0001);
        assertEquals(1.5, range.getMax(), 0.0001);
    }

    @Test
    public void testEquals() {
        StandardGanttRenderer r1 = new StandardGanttRenderer();
        StandardGanttRenderer r2 = new StandardGanttRenderer();
        assertTrue(r1.equals(r2));
        assertFalse(r1.equals(null));
        
        r1.setProgressVisible(false);
        assertFalse(r1.equals(r2));
        r2.setProgressVisible(false);
        assertTrue(r1.equals(r2));
        
        r1.setBarXWidth(2.0);
        assertFalse(r1.equals(r2));
        r2.setBarXWidth(2.0);
        assertTrue(r1.equals(r2));
    }

    @Test
    public void testSerialization() {
        StandardGanttRenderer r1 = new StandardGanttRenderer();
        StandardGanttRenderer r2 = (StandardGanttRenderer) TestUtils.serialized(r1);
        assertTrue(r1.equals(r2));
    }
}
