package com.github.kpasag.duskhollow.ui.model;

import com.github.kpasag.duskhollow.DuskHollow;


import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/**
 * Base class for all view models.
 *
 * @author Cedrik Melendez
 * @author Kyle Pasag
 *
 * @version 1.0
 */
public abstract class ViewModel {
    protected final DuskHollow game;
    protected final PropertyChangeSupport propertyChangeSupport;


    /**
     * Constructs the view model.
     *
     * @param game the game instance
     */
    public ViewModel(DuskHollow game) {
        this.game = game;
        this.propertyChangeSupport = new PropertyChangeSupport( this);

    }

    /**
     * Creates a typed listener for a named property change.
     *
     * @param propertyName the property to listen for
     * @param propType the class to cast the new value for
     * @param consumer the callback called when the property changes
     * @param <T> the type of the property value
     */
    public <T> void onPropertyChange(String propertyName, Class<T> propType, OnPropertyChange<T> consumer) {
        this.propertyChangeSupport.addPropertyChangeListener(propertyName, evt -> {
            consumer.onChange(propType.cast(evt.getNewValue()));
        });
    }

    /**
     * Removes all property listeners
     */
    public void clearPropertyChanges() {
        for(PropertyChangeListener listener : this.propertyChangeSupport.getPropertyChangeListeners()) {
            this.propertyChangeSupport.removePropertyChangeListener(listener);
        }
    }

    /**
     * Functional interface for receiving typer property change callbacks.
     * @param <T> the type of the changed property value
     */
    @FunctionalInterface
    public interface OnPropertyChange<T> {
        void onChange(T value);
    }
}
