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
import java.util.Date;
import org.jfree.chart3d.data.gantt.GanttDataItem;
import org.jfree.chart3d.data.gantt.TaskStatus;

public class StandardGanttColorSourceTest {

    @Test
    public void testDefaultConstructor() {
        StandardGanttColorSource source = new StandardGanttColorSource();
        
        GanttDataItem notStarted = new GanttDataItem("t1", "Task", new Date(), new Date(), 0.0, TaskStatus.NOT_STARTED);
        GanttDataItem inProgress = new GanttDataItem("t2", "Task", new Date(), new Date(), 0.5, TaskStatus.IN_PROGRESS);
        GanttDataItem completed = new GanttDataItem("t3", "Task", new Date(), new Date(), 1.0, TaskStatus.COMPLETED);
        GanttDataItem delayed = new GanttDataItem("t4", "Task", new Date(), new Date(), 0.3, TaskStatus.DELAYED);
        GanttDataItem cancelled = new GanttDataItem("t5", "Task", new Date(), new Date(), 0.0, TaskStatus.CANCELLED);
        
        assertEquals(TaskStatus.NOT_STARTED.getDefaultColor(), source.getColor(0, 0, notStarted));
        assertEquals(TaskStatus.IN_PROGRESS.getDefaultColor(), source.getColor(0, 0, inProgress));
        assertEquals(TaskStatus.COMPLETED.getDefaultColor(), source.getColor(0, 0, completed));
        assertEquals(TaskStatus.DELAYED.getDefaultColor(), source.getColor(0, 0, delayed));
        assertEquals(TaskStatus.CANCELLED.getDefaultColor(), source.getColor(0, 0, cancelled));
    }

    @Test
    public void testCustomConstructor() {
        Color notStartedColor = Color.BLACK;
        Color inProgressColor = Color.BLUE;
        Color completedColor = Color.GREEN;
        Color delayedColor = Color.ORANGE;
        Color cancelledColor = Color.RED;
        
        StandardGanttColorSource source = new StandardGanttColorSource(
                notStartedColor, inProgressColor, completedColor, delayedColor, cancelledColor);
        
        GanttDataItem notStarted = new GanttDataItem("t1", "Task", new Date(), new Date(), 0.0, TaskStatus.NOT_STARTED);
        GanttDataItem inProgress = new GanttDataItem("t2", "Task", new Date(), new Date(), 0.5, TaskStatus.IN_PROGRESS);
        GanttDataItem completed = new GanttDataItem("t3", "Task", new Date(), new Date(), 1.0, TaskStatus.COMPLETED);
        GanttDataItem delayed = new GanttDataItem("t4", "Task", new Date(), new Date(), 0.3, TaskStatus.DELAYED);
        GanttDataItem cancelled = new GanttDataItem("t5", "Task", new Date(), new Date(), 0.0, TaskStatus.CANCELLED);
        
        assertEquals(notStartedColor, source.getColor(0, 0, notStarted));
        assertEquals(inProgressColor, source.getColor(0, 0, inProgress));
        assertEquals(completedColor, source.getColor(0, 0, completed));
        assertEquals(delayedColor, source.getColor(0, 0, delayed));
        assertEquals(cancelledColor, source.getColor(0, 0, cancelled));
    }

    @Test
    public void testGetLegendColor() {
        StandardGanttColorSource source = new StandardGanttColorSource();
        
        assertEquals(TaskStatus.NOT_STARTED.getDefaultColor(), source.getLegendColor(TaskStatus.NOT_STARTED));
        assertEquals(TaskStatus.IN_PROGRESS.getDefaultColor(), source.getLegendColor(TaskStatus.IN_PROGRESS));
        assertEquals(TaskStatus.COMPLETED.getDefaultColor(), source.getLegendColor(TaskStatus.COMPLETED));
        assertEquals(TaskStatus.DELAYED.getDefaultColor(), source.getLegendColor(TaskStatus.DELAYED));
        assertEquals(TaskStatus.CANCELLED.getDefaultColor(), source.getLegendColor(TaskStatus.CANCELLED));
    }

    @Test
    public void testEquals() {
        StandardGanttColorSource s1 = new StandardGanttColorSource();
        StandardGanttColorSource s2 = new StandardGanttColorSource();
        assertTrue(s1.equals(s2));
        assertFalse(s1.equals(null));
        
        StandardGanttColorSource s3 = new StandardGanttColorSource(
                Color.RED, Color.BLUE, Color.GREEN, Color.ORANGE, Color.BLACK);
        assertFalse(s1.equals(s3));
    }

    @Test
    public void testSerialization() {
        StandardGanttColorSource s1 = new StandardGanttColorSource();
        StandardGanttColorSource s2 = (StandardGanttColorSource) TestUtils.serialized(s1);
        assertTrue(s1.equals(s2));
    }
}
