<?xml version="1.0" encoding="UTF-8"?>
<tileset version="1.10" tiledversion="1.11.2" name="objects" tilewidth="224" tileheight="160" tilecount="5" columns="0">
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
   <property name="attackSound" value="SWING"/>
   <property name="damage" type="float" value="7"/>
   <property name="damageDelay" type="float" value="0.6"/>
   <property name="life" type="float" value="12"/>
   <property name="lifeReg" type="float" value="0.25"/>
   <property name="speed" type="float" value="4"/>
  </properties>
  <image source="objects/player.png" width="32" height="32"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="13.0488" y="21.2423" width="6.7773" height="4.34961">
    <ellipse/>
   </object>
   <object id="2" name="attack_sensor_down" x="0.0909" y="11.8636" width="31.8182" height="20.2727">
    <properties>
     <property name="sensor" type="bool" value="true"/>
    </properties>
   </object>
   <object id="3" name="attack_sensor_left" x="0.0909318" y="0.136368" width="19.4545" height="32.0909">
    <properties>
     <property name="sensor" type="bool" value="true"/>
    </properties>
   </object>
   <object id="4" name="attack_sensor_right" x="12.3636" y="0.22725" width="19.6364" height="31.5455">
    <properties>
     <property name="sensor" type="bool" value="true"/>
    </properties>
   </object>
   <object id="5" name="attack_sensor_up" x="0.409068" y="0.545477" width="31.5455" height="21.4545">
    <properties>
     <property name="sensor" type="bool" value="true"/>
    </properties>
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
 <tile id="12" type="Prop">
  <properties>
   <property name="atlasAsset" value="OBJECTS"/>
  </properties>
  <image source="../structures/houses/DarkRedSchool.png" width="224" height="160"/>
  <objectgroup draworder="index" id="3">
   <object id="2" x="1" y="5" width="214" height="154"/>
  </objectgroup>
 </tile>
</tileset>
