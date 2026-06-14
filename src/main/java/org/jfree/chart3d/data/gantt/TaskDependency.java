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

/**
 * Represents a dependency between two tasks in a Gantt chart.
 */
public class TaskDependency implements Serializable {

    private static final long serialVersionUID = 1L;

    private final Comparable<?> predecessorTaskKey;
    
    private final Comparable<?> successorTaskKey;
    
    /**
     * Creates a new task dependency.
     * 
     * @param predecessorTaskKey  the key for the predecessor task.
     * @param successorTaskKey  the key for the successor task.
     */
    public TaskDependency(Comparable<?> predecessorTaskKey, 
            Comparable<?> successorTaskKey) {
        this.predecessorTaskKey = predecessorTaskKey;
        this.successorTaskKey = successorTaskKey;
    }
    
    /**
     * Returns the key for the predecessor task.
     * 
     * @return The predecessor task key.
     */
    public Comparable<?> getPredecessorTaskKey() {
        return this.predecessorTaskKey;
    }
    
    /**
     * Returns the key for the successor task.
     * 
     * @return The successor task key.
     */
    public Comparable<?> getSuccessorTaskKey() {
        return this.successorTaskKey;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TaskDependency)) {
            return false;
        }
        TaskDependency that = (TaskDependency) obj;
        if (!this.predecessorTaskKey.equals(that.predecessorTaskKey)) {
            return false;
        }
        if (!this.successorTaskKey.equals(that.successorTaskKey)) {
            return false;
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        int hash = 5;
        hash = 29 * hash + this.predecessorTaskKey.hashCode();
        hash = 29 * hash + this.successorTaskKey.hashCode();
        return hash;
    }
}
