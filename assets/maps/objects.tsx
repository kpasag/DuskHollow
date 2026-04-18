<?xml version="1.0" encoding="UTF-8"?>
<tileset version="1.10" tiledversion="1.11.2" name="objects" tilewidth="224" tileheight="176" tilecount="12" columns="0">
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
   <property name="damageDelay" type="float" value="0.5"/>
   <property name="life" type="float" value="20"/>
   <property name="lifeReg" type="float" value="0.25"/>
   <property name="speed" type="float" value="4"/>
  </properties>
  <image source="objects/player.png" width="32" height="32"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="13.0488" y="21.2423" width="6.7773" height="4.34961">
    <ellipse/>
   </object>
   <object id="2" name="attack_sensor_down" x="0.0909" y="11.8636" width="31.8182" height="23.9394">
    <properties>
     <property name="sensor" type="bool" value="true"/>
    </properties>
   </object>
   <object id="3" name="attack_sensor_left" x="-3.57573" y="0.136368" width="23.1212" height="32.0909">
    <properties>
     <property name="sensor" type="bool" value="true"/>
    </properties>
   </object>
   <object id="4" name="attack_sensor_right" x="12.3636" y="0.22725" width="22.9697" height="31.5455">
    <properties>
     <property name="sensor" type="bool" value="true"/>
    </properties>
   </object>
   <object id="5" name="attack_sensor_up" x="0.409068" y="-2.78786" width="31.5455" height="24.7878">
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
 <tile id="13" type="Prop">
  <properties>
   <property name="atlasAsset" value="OBJECTS"/>
  </properties>
  <image source="../structures/houses/Blue House.png" width="196" height="176"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="21.4609" y="130.071" width="101.146" height="39.5626"/>
   <object id="2" x="122.607" y="118.874" width="64.3826" height="34.3374"/>
   <object id="3" x="18.5" y="48" width="55" height="122"/>
   <object id="5" x="167.5" y="79.25" width="22.5" height="39"/>
   <object id="6" x="167.5" y="79.25" width="22.5" height="39"/>
  </objectgroup>
 </tile>
 <tile id="14" type="GameObject">
  <properties>
   <property name="aggroRange" type="float" value="100"/>
   <property name="atlasAsset" value="OBJECTS"/>
   <property name="damage" type="float" value="4"/>
   <property name="damageDelay" type="float" value="1.5"/>
   <property name="life" type="float" value="8"/>
   <property name="lifeReg" type="float" value="0"/>
   <property name="speed" type="float" value="1.7"/>
   <property name="type" value="Enemy"/>
  </properties>
  <image source="objects/goblin.png" width="32" height="32"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="12" y="17.2727" width="8.09091" height="6.18182">
    <ellipse/>
   </object>
  </objectgroup>
 </tile>
 <tile id="15" type="GameObject">
  <properties>
   <property name="aggroRange" type="float" value="60"/>
   <property name="atlasAsset" value="OBJECTS"/>
   <property name="damage" type="float" value="7"/>
   <property name="damageDelay" type="float" value="3"/>
   <property name="life" type="float" value="6"/>
   <property name="lifeReg" type="float" value="0"/>
   <property name="speed" type="float" value="1.2"/>
   <property name="type" value="Enemy"/>
  </properties>
  <image source="objects/myconid.png" width="32" height="32"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="13.75" y="18.0568" width="5.75" height="6.19318">
    <ellipse/>
   </object>
  </objectgroup>
 </tile>
 <tile id="16" type="GameObject">
  <properties>
   <property name="aggroRange" type="float" value="80"/>
   <property name="atlasAsset" value="OBJECTS"/>
   <property name="damage" type="float" value="2"/>
   <property name="damageDelay" type="float" value="1"/>
   <property name="life" type="float" value="5"/>
   <property name="lifeReg" type="float" value="0"/>
   <property name="speed" type="float" value="1.5"/>
   <property name="type" value="Enemy"/>
  </properties>
  <image source="objects/goldenSlime.png" width="32" height="32"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="12.4205" y="14" width="7.70455" height="5.625">
    <ellipse/>
   </object>
  </objectgroup>
 </tile>
 <tile id="17" type="GameObject">
  <properties>
   <property name="aggroRange" type="float" value="80"/>
   <property name="atlasAsset" value="OBJECTS"/>
   <property name="damage" type="float" value="2"/>
   <property name="damageDelay" type="float" value="1"/>
   <property name="life" type="float" value="5"/>
   <property name="lifeReg" type="float" value="0"/>
   <property name="speed" type="float" value="1.5"/>
   <property name="type" value="Enemy"/>
  </properties>
  <image source="objects/blueSlime.png" width="32" height="32"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="13.3977" y="13.625" width="5.02273" height="5.68182">
    <ellipse/>
   </object>
  </objectgroup>
 </tile>
 <tile id="18" type="GameObject">
  <properties>
   <property name="aggroRange" type="float" value="80"/>
   <property name="atlasAsset" value="OBJECTS"/>
   <property name="damage" type="float" value="2"/>
   <property name="damageDelay" type="float" value="1"/>
   <property name="life" type="float" value="5"/>
   <property name="lifeReg" type="float" value="0"/>
   <property name="speed" type="float" value="1.5"/>
   <property name="type" value="Enemy"/>
  </properties>
  <image source="objects/greenSlime.png" width="32" height="32"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="13.0795" y="13.6591" width="5.90909" height="5.46591">
    <ellipse/>
   </object>
  </objectgroup>
 </tile>
 <tile id="19" type="Prop">
  <properties>
   <property name="atlasAsset" value="OBJECTS"/>
  </properties>
  <image source="objects/portal.png" width="32" height="32"/>
  <objectgroup draworder="index" id="2">
   <object id="1" x="-4.39773" y="-3.72727" width="39.9659" height="39.0568">
    <ellipse/>
   </object>
  </objectgroup>
 </tile>
</tileset>
