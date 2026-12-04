package com.github.kpasag.duskhollow.utils;

import com.badlogic.gdx.tools.texturepacker.TexturePacker;

public class TexturePackerTool {
    public static void main(String[] args) {
        TexturePacker.Settings settings = new TexturePacker.Settings();
        settings.combineSubdirectories = true;
        settings.flattenPaths = false;
        settings.duplicatePadding = true;
        settings.filterMin = com.badlogic.gdx.graphics.Texture.TextureFilter.Nearest;
        settings.filterMag = com.badlogic.gdx.graphics.Texture.TextureFilter.Nearest;

        TexturePacker.process(settings, "assets_raw/objects", "assets/graphics", "objects");
    }
}
