package com.github.kpasag.duskhollow.asset;

import com.badlogic.gdx.assets.AssetDescriptor;

/**
 * An interface to handle assets.
 *
 * @author Kyle Pasag
 * @author Cedrik Melendez
 * @version 1.0
 */
public interface Asset<T> {
    /*
    AssetDescriptor is a class that acts as a container for metadata.
     */
    AssetDescriptor<T> getDescriptor();

}
