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
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import org.junit.jupiter.api.Test;
import org.jfree.chart3d.TestUtils;

public class TaskDependencyTest {

    @Test
    public void testConstructor() {
        TaskDependency dependency = new TaskDependency("task1", "task2");
        assertEquals("task1", dependency.getPredecessorTaskKey());
        assertEquals("task2", dependency.getSuccessorTaskKey());
    }

    @Test
    public void testEquals() {
        TaskDependency d1 = new TaskDependency("A", "B");
        TaskDependency d2 = new TaskDependency("A", "B");
        assertEquals(d1, d2);
        assertNotEquals(d1, null);
        
        TaskDependency d3 = new TaskDependency("C", "B");
        assertNotEquals(d1, d3);
        
        TaskDependency d4 = new TaskDependency("A", "D");
        assertNotEquals(d1, d4);
    }

    @Test
    public void testHashCode() {
        TaskDependency d1 = new TaskDependency("A", "B");
        TaskDependency d2 = new TaskDependency("A", "B");
        assertEquals(d1.hashCode(), d2.hashCode());
    }

    @Test
    public void testSerialization() {
        TaskDependency d1 = new TaskDependency("task1", "task2");
        TaskDependency d2 = (TaskDependency) TestUtils.serialized(d1);
        assertEquals(d1, d2);
    }
}
