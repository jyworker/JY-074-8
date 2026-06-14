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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import java.awt.Color;

public class TaskStatusTest {

    @Test
    public void testValues() {
        TaskStatus[] values = TaskStatus.values();
        assertEquals(5, values.length);
        assertEquals(TaskStatus.NOT_STARTED, values[0]);
        assertEquals(TaskStatus.IN_PROGRESS, values[1]);
        assertEquals(TaskStatus.COMPLETED, values[2]);
        assertEquals(TaskStatus.DELAYED, values[3]);
        assertEquals(TaskStatus.CANCELLED, values[4]);
    }

    @Test
    public void testDefaultColors() {
        assertEquals(new Color(200, 200, 200), TaskStatus.NOT_STARTED.getDefaultColor());
        assertEquals(new Color(50, 150, 250), TaskStatus.IN_PROGRESS.getDefaultColor());
        assertEquals(new Color(50, 200, 100), TaskStatus.COMPLETED.getDefaultColor());
        assertEquals(new Color(255, 150, 50), TaskStatus.DELAYED.getDefaultColor());
        assertEquals(new Color(255, 100, 100), TaskStatus.CANCELLED.getDefaultColor());
    }

    @Test
    public void testValueOf() {
        assertEquals(TaskStatus.NOT_STARTED, TaskStatus.valueOf("NOT_STARTED"));
        assertEquals(TaskStatus.IN_PROGRESS, TaskStatus.valueOf("IN_PROGRESS"));
        assertEquals(TaskStatus.COMPLETED, TaskStatus.valueOf("COMPLETED"));
        assertEquals(TaskStatus.DELAYED, TaskStatus.valueOf("DELAYED"));
        assertEquals(TaskStatus.CANCELLED, TaskStatus.valueOf("CANCELLED"));
    }

    @Test
    public void testDefaultColorNotNull() {
        for (TaskStatus status : TaskStatus.values()) {
            assertNotNull(status.getDefaultColor());
        }
    }
}
