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

package org.jfree.chart3d.data.gantt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.jfree.chart3d.TestUtils;

import java.awt.Color;
import java.util.Date;

public class GanttDataItemTest {

    @Test
    public void testConstructor() {
        Date start = new Date(1000);
        Date end = new Date(2000);
        GanttDataItem item = new GanttDataItem("task1", "Task 1", start, end, 0.5, TaskStatus.IN_PROGRESS);
        
        assertEquals("task1", item.getTaskKey());
        assertEquals("Task 1", item.getDescription());
        assertEquals(start, item.getStartTime());
        assertEquals(end, item.getEndTime());
        assertEquals(0.5, item.getProgress(), 0.0001);
        assertEquals(TaskStatus.IN_PROGRESS, item.getStatus());
        assertFalse(item.isMilestone());
        assertEquals(TaskStatus.IN_PROGRESS.getDefaultColor(), item.getColor());
    }

    @Test
    public void testCreateMilestone() {
        Date date = new Date(1500);
        GanttDataItem milestone = GanttDataItem.createMilestone("milestone1", "Milestone 1", date, TaskStatus.COMPLETED);
        
        assertEquals("milestone1", milestone.getTaskKey());
        assertEquals("Milestone 1", milestone.getDescription());
        assertEquals(date, milestone.getStartTime());
        assertEquals(date, milestone.getEndTime());
        assertEquals(1.0, milestone.getProgress(), 0.0001);
        assertEquals(TaskStatus.COMPLETED, milestone.getStatus());
        assertTrue(milestone.isMilestone());
    }

    @Test
    public void testCustomColor() {
        Date start = new Date(1000);
        Date end = new Date(2000);
        Color customColor = Color.RED;
        GanttDataItem item = new GanttDataItem("task1", "Task 1", start, end, 0.5, TaskStatus.IN_PROGRESS, customColor);
        
        assertEquals(customColor, item.getColor());
    }

    @Test
    public void testEquals() {
        Date start = new Date(1000);
        Date end = new Date(2000);
        GanttDataItem item1 = new GanttDataItem("task1", "Task 1", start, end, 0.5, TaskStatus.IN_PROGRESS);
        GanttDataItem item2 = new GanttDataItem("task1", "Task 1", start, end, 0.5, TaskStatus.IN_PROGRESS);
        
        assertEquals(item1, item2);
        assertFalse(item1.equals(null));
    }

    @Test
    public void testSerialization() {
        Date start = new Date(1000);
        Date end = new Date(2000);
        GanttDataItem item1 = new GanttDataItem("task1", "Task 1", start, end, 0.5, TaskStatus.IN_PROGRESS);
        GanttDataItem item2 = (GanttDataItem) TestUtils.serialized(item1);
        assertEquals(item1, item2);
    }
}
