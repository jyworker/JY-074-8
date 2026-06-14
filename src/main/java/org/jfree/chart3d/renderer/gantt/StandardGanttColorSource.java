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

import java.awt.Color;
import java.io.Serializable;
import org.jfree.chart3d.data.gantt.GanttDataItem;
import org.jfree.chart3d.data.gantt.TaskStatus;
import org.jfree.chart3d.internal.Args;

/**
 * A standard implementation of the {@link GanttColorSource} interface that
 * colors tasks based on their status.
 */
public class StandardGanttColorSource implements GanttColorSource, Serializable {

    private static final long serialVersionUID = 1L;

    private final Color notStartedColor;
    private final Color inProgressColor;
    private final Color completedColor;
    private final Color delayedColor;
    private final Color cancelledColor;

    /**
     * Creates a new instance with default colors based on task status.
     */
    public StandardGanttColorSource() {
        this(TaskStatus.NOT_STARTED.getDefaultColor(),
             TaskStatus.IN_PROGRESS.getDefaultColor(),
             TaskStatus.COMPLETED.getDefaultColor(),
             TaskStatus.DELAYED.getDefaultColor(),
             TaskStatus.CANCELLED.getDefaultColor());
    }
    
    /**
     * Creates a new instance with the specified colors.
     * 
     * @param notStartedColor  color for not started tasks.
     * @param inProgressColor  color for in progress tasks.
     * @param completedColor  color for completed tasks.
     * @param delayedColor  color for delayed tasks.
     * @param cancelledColor  color for cancelled tasks.
     */
    public StandardGanttColorSource(Color notStartedColor, 
            Color inProgressColor, Color completedColor, 
            Color delayedColor, Color cancelledColor) {
        Args.nullNotPermitted(notStartedColor, "notStartedColor");
        Args.nullNotPermitted(inProgressColor, "inProgressColor");
        Args.nullNotPermitted(completedColor, "completedColor");
        Args.nullNotPermitted(delayedColor, "delayedColor");
        Args.nullNotPermitted(cancelledColor, "cancelledColor");
        this.notStartedColor = notStartedColor;
        this.inProgressColor = inProgressColor;
        this.completedColor = completedColor;
        this.delayedColor = delayedColor;
        this.cancelledColor = cancelledColor;
    }
    
    @Override
    public Color getColor(int resourceIndex, int taskIndex, GanttDataItem item) {
        if (item.getColor() != null) {
            return item.getColor();
        }
        return getLegendColor(item.getStatus());
    }
    
    @Override
    public Color getLegendColor(TaskStatus status) {
        switch (status) {
            case NOT_STARTED:
                return this.notStartedColor;
            case IN_PROGRESS:
                return this.inProgressColor;
            case COMPLETED:
                return this.completedColor;
            case DELAYED:
                return this.delayedColor;
            case CANCELLED:
                return this.cancelledColor;
            default:
                return Color.GRAY;
        }
    }
    
    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StandardGanttColorSource)) {
            return false;
        }
        StandardGanttColorSource that = (StandardGanttColorSource) obj;
        if (!this.notStartedColor.equals(that.notStartedColor)) {
            return false;
        }
        if (!this.inProgressColor.equals(that.inProgressColor)) {
            return false;
        }
        if (!this.completedColor.equals(that.completedColor)) {
            return false;
        }
        if (!this.delayedColor.equals(that.delayedColor)) {
            return false;
        }
        if (!this.cancelledColor.equals(that.cancelledColor)) {
            return false;
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 59 * hash + this.notStartedColor.hashCode();
        hash = 59 * hash + this.inProgressColor.hashCode();
        hash = 59 * hash + this.completedColor.hashCode();
        hash = 59 * hash + this.delayedColor.hashCode();
        hash = 59 * hash + this.cancelledColor.hashCode();
        return hash;
    }
}
