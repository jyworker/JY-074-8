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
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;
import org.jfree.chart3d.TestUtils;

import java.util.Date;
import java.util.List;

public class StandardGanttDatasetTest {

    @Test
    public void testAddResource() {
        StandardGanttDataset<String> dataset = new StandardGanttDataset<>();
        dataset.addResource("Resource 1");
        dataset.addResource("Resource 2");
        
        assertEquals(2, dataset.getResourceCount());
        assertEquals(List.of("Resource 1", "Resource 2"), dataset.getResourceKeys());
    }

    @Test
    public void testAddTask() {
        StandardGanttDataset<String> dataset = new StandardGanttDataset<>();
        dataset.addResource("Resource 1");
        
        Date start = new Date(1000);
        Date end = new Date(2000);
        GanttDataItem task = new GanttDataItem("task1", "Task 1", start, end, 0.5, TaskStatus.IN_PROGRESS);
        dataset.addTask("Resource 1", task);
        
        assertEquals(1, dataset.getTaskCount(0));
        assertEquals(task, dataset.getTask(0, 0));
        assertEquals(task, dataset.getTaskByKey("task1"));
    }

    @Test
    public void testDateRange() {
        StandardGanttDataset<String> dataset = new StandardGanttDataset<>();
        dataset.addResource("Resource 1");
        
        Date start1 = new Date(1000);
        Date end1 = new Date(2000);
        Date start2 = new Date(500);
        Date end2 = new Date(3000);
        
        dataset.addTask("Resource 1", new GanttDataItem("task1", "Task 1", start1, end1, 0.5, TaskStatus.IN_PROGRESS));
        dataset.addTask("Resource 1", new GanttDataItem("task2", "Task 2", start2, end2, 0.3, TaskStatus.NOT_STARTED));
        
        assertEquals(start2, dataset.getMinStartTime());
        assertEquals(end2, dataset.getMaxEndTime());
    }

    @Test
    public void testEmptyDatasetDateRange() {
        StandardGanttDataset<String> dataset = new StandardGanttDataset<>();
        assertNull(dataset.getMinStartTime());
        assertNull(dataset.getMaxEndTime());
    }

    @Test
    public void testAddDependency() {
        StandardGanttDataset<String> dataset = new StandardGanttDataset<>();
        dataset.addResource("Resource 1");
        
        Date start1 = new Date(1000);
        Date end1 = new Date(2000);
        Date start2 = new Date(2000);
        Date end2 = new Date(3000);
        
        dataset.addTask("Resource 1", new GanttDataItem("task1", "Task 1", start1, end1, 1.0, TaskStatus.COMPLETED));
        dataset.addTask("Resource 1", new GanttDataItem("task2", "Task 2", start2, end2, 0.0, TaskStatus.NOT_STARTED));
        
        dataset.addDependency("task1", "task2");
        
        assertEquals(1, dataset.getDependencies().size());
        assertEquals("task1", dataset.getDependencies().get(0).getPredecessorTaskKey());
        assertEquals("task2", dataset.getDependencies().get(0).getSuccessorTaskKey());
    }

    @Test
    public void testAddDependencyObject() {
        StandardGanttDataset<String> dataset = new StandardGanttDataset<>();
        TaskDependency dependency = new TaskDependency("A", "B");
        dataset.addDependency(dependency);
        
        assertEquals(1, dataset.getDependencies().size());
        assertEquals(dependency, dataset.getDependencies().get(0));
    }

    @Test
    public void testGetTaskByKeyNotFound() {
        StandardGanttDataset<String> dataset = new StandardGanttDataset<>();
        assertNull(dataset.getTaskByKey("nonexistent"));
    }

    @Test
    public void testSerialization() {
        StandardGanttDataset<String> dataset = new StandardGanttDataset<>();
        dataset.addResource("Resource 1");
        
        Date start = new Date(1000);
        Date end = new Date(2000);
        GanttDataItem task = new GanttDataItem("task1", "Task 1", start, end, 0.5, TaskStatus.IN_PROGRESS);
        dataset.addTask("Resource 1", task);
        dataset.addDependency("task1", "task2");
        
        StandardGanttDataset<?> dataset2 = (StandardGanttDataset<?>) TestUtils.serialized(dataset);
        assertEquals(dataset.getResourceCount(), dataset2.getResourceCount());
        assertEquals(dataset.getTaskCount(0), dataset2.getTaskCount(0));
    }
}
