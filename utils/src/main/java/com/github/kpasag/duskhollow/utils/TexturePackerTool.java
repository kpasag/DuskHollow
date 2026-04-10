package com.github.kpasag.duskhollow.utils;

import com.badlogic.gdx.tools.texturepacker.TexturePacker;

public class TexturePackerTool {
    public static void main(String[] args) {
        TexturePacker.Settings settings = new TexturePacker.Settings();
        settings.combineSubdirectories = true;
        settings.flattenPaths = false;

        TexturePacker.process(settings, "assets_raw", "assets/graphics", "objects");
    }
}
