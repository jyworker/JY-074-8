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

import java.awt.Color;

/**
 * Represents the status of a task in a Gantt chart.
 */
public enum TaskStatus {
    
    /** The task has not yet started. */
    NOT_STARTED(new Color(200, 200, 200)),
    
    /** The task is currently in progress. */
    IN_PROGRESS(new Color(50, 150, 250)),
    
    /** The task has been completed successfully. */
    COMPLETED(new Color(50, 200, 100)),
    
    /** The task is delayed or behind schedule. */
    DELAYED(new Color(255, 150, 50)),
    
    /** The task has been cancelled. */
    CANCELLED(new Color(255, 100, 100));
    
    private final Color defaultColor;
    
    TaskStatus(Color defaultColor) {
        this.defaultColor = defaultColor;
    }
    
    /**
     * Returns the default color associated with this status.
     * 
     * @return The default color.
     */
    public Color getDefaultColor() {
        return this.defaultColor;
    }
}
