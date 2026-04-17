<?xml version="1.0" encoding="UTF-8"?>
<tileset version="1.10" tiledversion="1.12.1" name="objects" tilewidth="224" tileheight="176" tilecount="6" columns="0">
 <grid orientation="orthogonal" width="1" height="1"/>
 <tile id="1" type="Prop">
  <properties>
   <property name="atlasAsset" value="OBJECTS"/>
  </properties>
  <image source="objects/house.png" width="128" height="112"/>
  <objectgroup draworder="index" id="2">
   <object id="2" x="4.5" y="72.5" width="66.3333" height="31"/>
   <object id="3" x="55" y="63" width="71" height="30.1667"/>
  </objectgroup>
 </tile>
 <tile id="5" type="GameObject">
  <properties>
   <property name="animation" value="IDLE"/>
   <property name="animationSpeed" type="float" value="1"/>
   <property name="atlasAsset" value="OBJECTS"/>
   <property name="speed" type="float" value="4"/>
  </properties>
  <image source="objects/player.png" width="32" height="32"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="13.0488" y="21.2423" width="6.7773" height="4.34961">
    <ellipse/>
   </object>
  </objectgroup>
 </tile>
 <tile id="7" type="Prop">
  <properties>
   <property name="atlasAsset" value="OBJECTS"/>
  </properties>
  <image source="objects/tree.png" width="32" height="48"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="11.0909" y="35.6364">
    <polygon points="0,0 -3.45455,7.45455 2.72727,10.7273 10,10.7273 12.9091,7.81818 8.72727,0.363636"/>
   </object>
  </objectgroup>
 </tile>
 <tile id="11" type="Prop">
  <properties>
   <property name="atlasAsset" value="OBJECTS"/>
  </properties>
  <image source="../trees/Trees/Tile_04.png" width="32" height="48"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="9.78482" y="44.5753">
    <polygon points="0,0 5.37879,2.74662 11.1009,2.63218 15.0492,-0.572212 7.89653,-9.04095 3.71938,-8.52596"/>
   </object>
  </objectgroup>
 </tile>
 <tile id="12">
  <properties>
   <property name="atlasAsset" value="OBJECTS"/>
  </properties>
  <image source="../structures/houses/DarkRedSchool.png" width="224" height="160"/>
  <objectgroup draworder="index" id="3">
   <object id="2" x="1" y="5" width="214" height="154"/>
  </objectgroup>
 </tile>
 <tile id="13">
  <properties>
   <property name="atlasAsset" value="OBJECT"/>
  </properties>
  <image source="../structures/npc_structures/Blue House.png" width="196" height="176"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="20" y="129" width="102" height="40.6667"/>
   <object id="2" x="122.667" y="118.333" width="65.3333" height="36"/>
  </objectgroup>
 </tile>
</tileset>
