<?xml version="1.0" encoding="UTF-8"?>
<tileset version="1.10" tiledversion="1.11.2" name="objects" tilewidth="128" tileheight="112" tilecount="10" columns="0">
 <grid orientation="orthogonal" width="1" height="1"/>
 <tile id="1">
  <image source="../structures/houses/Tile_00.png" width="128" height="112"/>
 </tile>
 <tile id="2">
  <image source="../trees/Trees/Tile_00.png" width="32" height="48"/>
 </tile>
 <tile id="3">
  <image source="../trees/Trees/Tile_04.png" width="32" height="48"/>
 </tile>
 <tile id="5">
  <properties>
   <property name="atlasAsset" value="OBJECTS"/>
   <property name="speed" type="float" value="4"/>
  </properties>
  <image source="../character/steve/SteveIdle/Tile_00.png" width="32" height="32"/>
 </tile>
 <tile id="6">
  <image source="../trees/MapleTree/Tile_00.png" width="32" height="48"/>
 </tile>
 <tile id="7">
  <image source="../trees/MapleTree/Tile_16.png" width="32" height="48"/>
 </tile>
 <tile id="8">
  <image source="../structures/misc/fountain/Tile_00.png" width="48" height="64"/>
  <animation>
   <frame tileid="8" duration="150"/>
   <frame tileid="9" duration="150"/>
   <frame tileid="10" duration="150"/>
   <frame tileid="11" duration="150"/>
  </animation>
 </tile>
 <tile id="9">
  <image source="../structures/misc/fountain/Tile_01.png" width="48" height="64"/>
 </tile>
 <tile id="10">
  <image source="../structures/misc/fountain/Tile_02.png" width="48" height="64"/>
 </tile>
 <tile id="11">
  <image source="../structures/misc/fountain/Tile_03.png" width="48" height="64"/>
 </tile>
</tileset>
