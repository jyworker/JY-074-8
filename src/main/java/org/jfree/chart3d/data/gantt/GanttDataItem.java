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
import java.io.Serializable;
import java.util.Date;
import org.jfree.chart3d.internal.Args;

/**
 * Represents a single task or milestone in a Gantt chart.
 */
public class GanttDataItem implements Serializable {

    private static final long serialVersionUID = 1L;

    private final Comparable<?> taskKey;
    
    private final String description;
    
    private final Date startTime;
    
    private final Date endTime;
    
    private final double progress;
    
    private final TaskStatus status;
    
    private final boolean milestone;
    
    private Color color;

    /**
     * Creates a new task item.
     * 
     * @param taskKey  the task key.
     * @param description  the task description.
     * @param startTime  the start time.
     * @param endTime  the end time.
     * @param progress  the progress percentage (0.0 to 1.0).
     * @param status  the task status.
     */
    public GanttDataItem(Comparable<?> taskKey, String description, 
            Date startTime, Date endTime, double progress, TaskStatus status) {
        this(taskKey, description, startTime, endTime, progress, status, 
                status.getDefaultColor(), false);
    }
    
    /**
     * Creates a new task item with a custom color.
     * 
     * @param taskKey  the task key.
     * @param description  the task description.
     * @param startTime  the start time.
     * @param endTime  the end time.
     * @param progress  the progress percentage (0.0 to 1.0).
     * @param status  the task status.
     * @param color  the custom color.
     */
    public GanttDataItem(Comparable<?> taskKey, String description, 
            Date startTime, Date endTime, double progress, TaskStatus status, 
            Color color) {
        this(taskKey, description, startTime, endTime, progress, status, color, false);
    }
    
    /**
     * Private constructor for creating both tasks and milestones.
     * 
     * @param taskKey  the task key.
     * @param description  the description.
     * @param startTime  the start time.
     * @param endTime  the end time.
     * @param progress  the progress percentage (0.0 to 1.0).
     * @param status  the status.
     * @param color  the color.
     * @param milestone  whether this is a milestone.
     */
    private GanttDataItem(Comparable<?> taskKey, String description, 
            Date startTime, Date endTime, double progress, TaskStatus status, 
            Color color, boolean milestone) {
        Args.nullNotPermitted(taskKey, "taskKey");
        Args.nullNotPermitted(startTime, "startTime");
        Args.nullNotPermitted(endTime, "endTime");
        Args.nullNotPermitted(status, "status");
        Args.nullNotPermitted(color, "color");
        if (progress < 0.0 || progress > 1.0) {
            throw new IllegalArgumentException("Progress must be between 0.0 and 1.0");
        }
        if (startTime.after(endTime)) {
            throw new IllegalArgumentException("Start time must be before end time");
        }
        this.taskKey = taskKey;
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
        this.progress = progress;
        this.status = status;
        this.color = color;
        this.milestone = milestone;
    }
    
    /**
     * Creates a new milestone item.
     * 
     * @param taskKey  the task key.
     * @param description  the milestone description.
     * @param date  the milestone date.
     * @param status  the status.
     * @return A new milestone item.
     */
    public static GanttDataItem createMilestone(Comparable<?> taskKey, 
            String description, Date date, TaskStatus status) {
        Args.nullNotPermitted(taskKey, "taskKey");
        Args.nullNotPermitted(date, "date");
        Args.nullNotPermitted(status, "status");
        return new GanttDataItem(taskKey, description, date, date, 1.0, 
                status, status.getDefaultColor(), true);
    }
    
    /**
     * Returns the task key.
     * 
     * @return The task key.
     */
    public Comparable<?> getTaskKey() {
        return this.taskKey;
    }
    
    /**
     * Returns the task description.
     * 
     * @return The description.
     */
    public String getDescription() {
        return this.description;
    }
    
    /**
     * Returns the start time.
     * 
     * @return The start time.
     */
    public Date getStartTime() {
        return this.startTime;
    }
    
    /**
     * Returns the end time.
     * 
     * @return The end time.
     */
    public Date getEndTime() {
        return this.endTime;
    }
    
    /**
     * Returns the duration in milliseconds.
     * 
     * @return The duration.
     */
    public long getDuration() {
        return this.endTime.getTime() - this.startTime.getTime();
    }
    
    /**
     * Returns the progress as a value between 0.0 and 1.0.
     * 
     * @return The progress.
     */
    public double getProgress() {
        return this.progress;
    }
    
    /**
     * Returns the task status.
     * 
     * @return The status.
     */
    public TaskStatus getStatus() {
        return this.status;
    }
    
    /**
     * Returns {@code true} if this item is a milestone, and {@code false}
     * otherwise.
     * 
     * @return A boolean.
     */
    public boolean isMilestone() {
        return this.milestone;
    }
    
    /**
     * Returns the color for this item.
     * 
     * @return The color.
     */
    public Color getColor() {
        return this.color;
    }
    
    /**
     * Sets the color for this item.
     * 
     * @param color  the color.
     */
    public void setColor(Color color) {
        this.color = color;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GanttDataItem)) {
            return false;
        }
        GanttDataItem that = (GanttDataItem) obj;
        if (!this.taskKey.equals(that.taskKey)) {
            return false;
        }
        if (!this.startTime.equals(that.startTime)) {
            return false;
        }
        if (!this.endTime.equals(that.endTime)) {
            return false;
        }
        if (Double.doubleToLongBits(this.progress) 
                != Double.doubleToLongBits(that.progress)) {
            return false;
        }
        if (this.status != that.status) {
            return false;
        }
        if (this.milestone != that.milestone) {
            return false;
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 47 * hash + this.taskKey.hashCode();
        hash = 47 * hash + this.startTime.hashCode();
        hash = 47 * hash + this.endTime.hashCode();
        hash = 47 * hash + (int) (Double.doubleToLongBits(this.progress) 
                ^ (Double.doubleToLongBits(this.progress) >>> 32));
        hash = 47 * hash + this.status.hashCode();
        hash = 47 * hash + (this.milestone ? 1 : 0);
        return hash;
    }
}
