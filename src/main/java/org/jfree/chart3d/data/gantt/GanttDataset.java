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

import java.util.Date;
import java.util.List;
import org.jfree.chart3d.data.Dataset3D;

/**
 * An interface for a dataset that can be used with a {@link GanttPlot3D}.
 * 
 * @param <R> The row (resource/category) key type.
 */
public interface GanttDataset<R extends Comparable<R>> extends Dataset3D {

    /**
     * Returns the number of resources (rows) in the dataset.
     * 
     * @return The resource count.
     */
    int getResourceCount();
    
    /**
     * Returns a list of the resource keys.
     * 
     * @return The resource keys.
     */
    List<R> getResourceKeys();
    
    /**
     * Returns the key for the specified resource index.
     * 
     * @param index  the resource index.
     * @return The resource key.
     */
    R getResourceKey(int index);
    
    /**
     * Returns the index of the specified resource key.
     * 
     * @param key  the resource key.
     * @return The index, or -1 if not found.
     */
    int getResourceIndex(R key);
    
    /**
     * Returns the number of tasks for a given resource.
     * 
     * @param resourceIndex  the resource index.
     * @return The task count.
     */
    int getTaskCount(int resourceIndex);
    
    /**
     * Returns a task item.
     * 
     * @param resourceIndex  the resource index.
     * @param taskIndex  the task index.
     * @return The task item.
     */
    GanttDataItem getTask(int resourceIndex, int taskIndex);
    
    /**
     * Returns the task with the specified key.
     * 
     * @param taskKey  the task key.
     * @return The task item, or {@code null} if not found.
     */
    GanttDataItem getTaskByKey(Comparable<?> taskKey);
    
    /**
     * Returns the start time of the earliest task in the dataset.
     * 
     * @return The earliest start time, or {@code null} if the dataset is empty.
     */
    Date getMinStartTime();
    
    /**
     * Returns the end time of the latest task in the dataset.
     * 
     * @return The latest end time, or {@code null} if the dataset is empty.
     */
    Date getMaxEndTime();
    
    /**
     * Returns a list of all task dependencies.
     * 
     * @return The dependencies.
     */
    List<TaskDependency> getDependencies();
}
