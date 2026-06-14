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

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jfree.chart3d.data.AbstractDataset3D;
import org.jfree.chart3d.data.Dataset3DChangeEvent;
import org.jfree.chart3d.internal.Args;

/**
 * A standard implementation of the {@link GanttDataset} interface.
 * 
 * @param <R> The resource key type.
 */
public class StandardGanttDataset<R extends Comparable<R>> 
        extends AbstractDataset3D 
        implements GanttDataset<R>, Serializable {

    private static final long serialVersionUID = 1L;

    private final List<R> resourceKeys;
    
    private final Map<R, List<GanttDataItem>> tasksByResource;
    
    private final Map<Comparable<?>, GanttDataItem> tasksByKey;
    
    private final List<TaskDependency> dependencies;

    /**
     * Creates a new empty dataset.
     */
    public StandardGanttDataset() {
        this.resourceKeys = new ArrayList<>();
        this.tasksByResource = new LinkedHashMap<>();
        this.tasksByKey = new LinkedHashMap<>();
        this.dependencies = new ArrayList<>();
    }
    
    /**
     * Adds a resource to the dataset.
     * 
     * @param resourceKey  the resource key.
     */
    public void addResource(R resourceKey) {
        Args.nullNotPermitted(resourceKey, "resourceKey");
        if (!this.resourceKeys.contains(resourceKey)) {
            this.resourceKeys.add(resourceKey);
            this.tasksByResource.put(resourceKey, new ArrayList<>());
            fireDatasetChanged(new Dataset3DChangeEvent(this, this));
        }
    }
    
    /**
     * Adds a task to the dataset.
     * 
     * @param resourceKey  the resource key.
     * @param task  the task item.
     */
    public void addTask(R resourceKey, GanttDataItem task) {
        Args.nullNotPermitted(resourceKey, "resourceKey");
        Args.nullNotPermitted(task, "task");
        
        if (!this.tasksByResource.containsKey(resourceKey)) {
            addResource(resourceKey);
        }
        
        List<GanttDataItem> tasks = this.tasksByResource.get(resourceKey);
        tasks.add(task);
        this.tasksByKey.put(task.getTaskKey(), task);
        fireDatasetChanged(new Dataset3DChangeEvent(this));
    }
    
    /**
     * Adds a dependency between two tasks.
     * 
     * @param dependency  the dependency.
     */
    public void addDependency(TaskDependency dependency) {
        Args.nullNotPermitted(dependency, "dependency");
        this.dependencies.add(dependency);
        fireDatasetChanged(new Dataset3DChangeEvent(this));
    }
    
    /**
     * Adds a dependency between two tasks.
     * 
     * @param predecessorKey  the predecessor task key.
     * @param successorKey  the successor task key.
     */
    public void addDependency(Comparable<?> predecessorKey, 
            Comparable<?> successorKey) {
        addDependency(new TaskDependency(predecessorKey, successorKey));
    }
    
    @Override
    public int getResourceCount() {
        return this.resourceKeys.size();
    }
    
    @Override
    public List<R> getResourceKeys() {
        return new ArrayList<>(this.resourceKeys);
    }
    
    @Override
    public R getResourceKey(int index) {
        return this.resourceKeys.get(index);
    }
    
    @Override
    public int getResourceIndex(R key) {
        return this.resourceKeys.indexOf(key);
    }
    
    @Override
    public int getTaskCount(int resourceIndex) {
        if (resourceIndex < 0 || resourceIndex >= this.resourceKeys.size()) {
            throw new IndexOutOfBoundsException("Resource index out of bounds");
        }
        R key = this.resourceKeys.get(resourceIndex);
        return this.tasksByResource.get(key).size();
    }
    
    @Override
    public GanttDataItem getTask(int resourceIndex, int taskIndex) {
        if (resourceIndex < 0 || resourceIndex >= this.resourceKeys.size()) {
            throw new IndexOutOfBoundsException("Resource index out of bounds");
        }
        R key = this.resourceKeys.get(resourceIndex);
        List<GanttDataItem> tasks = this.tasksByResource.get(key);
        if (taskIndex < 0 || taskIndex >= tasks.size()) {
            throw new IndexOutOfBoundsException("Task index out of bounds");
        }
        return tasks.get(taskIndex);
    }
    
    @Override
    public GanttDataItem getTaskByKey(Comparable<?> taskKey) {
        return this.tasksByKey.get(taskKey);
    }
    
    @Override
    public Date getMinStartTime() {
        Date min = null;
        for (R resourceKey : this.resourceKeys) {
            for (GanttDataItem task : this.tasksByResource.get(resourceKey)) {
                if (min == null || task.getStartTime().before(min)) {
                    min = task.getStartTime();
                }
            }
        }
        return min;
    }
    
    @Override
    public Date getMaxEndTime() {
        Date max = null;
        for (R resourceKey : this.resourceKeys) {
            for (GanttDataItem task : this.tasksByResource.get(resourceKey)) {
                if (max == null || task.getEndTime().after(max)) {
                    max = task.getEndTime();
                }
            }
        }
        return max;
    }
    
    @Override
    public List<TaskDependency> getDependencies() {
        return new ArrayList<>(this.dependencies);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StandardGanttDataset)) {
            return false;
        }
        StandardGanttDataset<?> that = (StandardGanttDataset<?>) obj;
        if (!this.resourceKeys.equals(that.resourceKeys)) {
            return false;
        }
        if (!this.tasksByResource.equals(that.tasksByResource)) {
            return false;
        }
        if (!this.dependencies.equals(that.dependencies)) {
            return false;
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 47 * hash + this.resourceKeys.hashCode();
        hash = 47 * hash + this.tasksByResource.hashCode();
        hash = 47 * hash + this.dependencies.hashCode();
        return hash;
    }
}
