package com.pricefinder.app.data

import com.pricefinder.app.model.ProductImage

object ProductImages {

    private val byId: Map<String, ProductImage> = mapOf(
        "am90" to ProductImage(
            "https://upload.wikimedia.org/wikipedia/commons/e/e2/Air_Max_90.png",
            "Footshop, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:Air_Max_90.png"
        ),
        "samba" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/7b/Adidas_samba_black.jpg/960px-Adidas_samba_black.jpg",
            "Glen Bowman, CC BY-SA 2.0",
            "https://commons.wikimedia.org/wiki/File:Adidas_samba_black.jpg"
        ),
        "nb550" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/75/New_Balance_550.jpg/960px-New_Balance_550.jpg",
            "LeDroider, CC0",
            "https://commons.wikimedia.org/wiki/File:New_Balance_550.jpg"
        ),
        "dunk" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/3/34/Nike_Dunk_Low_Retro_%22Varsity_Green%22.jpg/960px-Nike_Dunk_Low_Retro_%22Varsity_Green%22.jpg",
            "Doge24190, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:Nike_Dunk_Low_Retro_%22Varsity_Green%22.jpg"
        ),
        "kayano" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/0/03/Gel-Kayano_14_Artizia.jpg/960px-Gel-Kayano_14_Artizia.jpg",
            "LeDroider, CC0",
            "https://commons.wikimedia.org/wiki/File:Gel-Kayano_14_Artizia.jpg"
        ),
        "chuck70" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/99/Converse-Chuck_70.jpg/960px-Converse-Chuck_70.jpg",
            "Converse, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:Converse-Chuck_70.jpg"
        ),
        "speedcat" to ProductImage(
            "https://upload.wikimedia.org/wikipedia/commons/5/57/Speedcat_OG_Sneakers_PUMA.jpg",
            "Shizxcxzczx, CC0",
            "https://commons.wikimedia.org/wiki/File:Speedcat_OG_Sneakers_PUMA.jpg"
        ),
        "af1" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/7e/Nike_air_Force_1_white_on_white.jpg/960px-Nike_air_Force_1_white_on_white.jpg",
            "HI 622, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:Nike_air_Force_1_white_on_white.jpg"
        ),
        "aj1mid" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/9b/Air_Jordan_1_Mid_02.jpg/960px-Air_Jordan_1_Mid_02.jpg",
            "Pangalau, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:Air_Jordan_1_Mid_02.jpg"
        ),
        "gazelle" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/1/15/Adidas_Gazelle_Indoor.jpg/960px-Adidas_Gazelle_Indoor.jpg",
            "LeDroider, CC0",
            "https://commons.wikimedia.org/wiki/File:Adidas_Gazelle_Indoor.jpg"
        ),
        "campus" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/f/f5/Adidas_Campus_00s.jpg/960px-Adidas_Campus_00s.jpg",
            "LeDroider, CC0",
            "https://commons.wikimedia.org/wiki/File:Adidas_Campus_00s.jpg"
        ),
        "gt2160" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/94/Asics_GT-2160.jpg/960px-Asics_GT-2160.jpg",
            "LeDroider, CC0",
            "https://commons.wikimedia.org/wiki/File:Asics_GT-2160.jpg"
        ),
        "suede" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/f/f3/Puma_Suede.jpg/960px-Puma_Suede.jpg",
            "LeDroider, CC0",
            "https://commons.wikimedia.org/wiki/File:Puma_Suede.jpg"
        ),
        "clifton" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/6/62/Hoka_Clifton_7_shoes.jpg/960px-Hoka_Clifton_7_shoes.jpg",
            "Ssu, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:Hoka_Clifton_7_shoes.jpg"
        ),
        "vomero5" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/7a/Nike_Zoom_Vomero_5.jpg/960px-Nike_Zoom_Vomero_5.jpg",
            "LeDroider, CC0",
            "https://commons.wikimedia.org/wiki/File:Nike_Zoom_Vomero_5.jpg"
        ),
        "tn" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/2/20/Nike_Air_Max_Plus_%28604133-050%29.jpg/960px-Nike_Air_Max_Plus_%28604133-050%29.jpg",
            "Bojan Cvetanović, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:Nike_Air_Max_Plus_(604133-050).jpg"
        ),
        "dm1460" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/6/69/Dr._Martens_1460_03.jpg/960px-Dr._Martens_1460_03.jpg",
            "Pannet, CC BY 4.0",
            "https://commons.wikimedia.org/wiki/File:Dr._Martens_1460_03.jpg"
        ),
        "uggmini" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/5/57/Ugg_boots_2_2019-11-16.jpg/960px-Ugg_boots_2_2019-11-16.jpg",
            "FASTILY, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:Ugg_boots_2_2019-11-16.jpg"
        ),
        "arizona" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/c/cc/Birkenstock_Arizona_ESD.jpg/960px-Birkenstock_Arizona_ESD.jpg",
            "Phiarc, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:Birkenstock_Arizona_ESD.jpg"
        ),
        "blundstone" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/d/d3/Blundstone_528.JPG/960px-Blundstone_528.JPG",
            "406mrz, CC BY-SA 3.0",
            "https://commons.wikimedia.org/wiki/File:Blundstone_528.JPG"
        ),
        "maya" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/9d/Moncler_doudoune_logo.jpg/960px-Moncler_doudoune_logo.jpg",
            "Arroser, CC BY-SA 3.0",
            "https://commons.wikimedia.org/wiki/File:Moncler_doudoune_logo.jpg"
        ),
        "ma1" to ProductImage(
            "https://upload.wikimedia.org/wikipedia/commons/d/df/MA-1_Jacket_in_petrol.jpg",
            "Spuggie, CC BY 2.5",
            "https://commons.wikimedia.org/wiki/File:MA-1_Jacket_in_petrol.jpg"
        ),
        "l1212" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/f/fb/Vintage_90%27s_Lacoste_Polo_Shirt.jpg/960px-Vintage_90%27s_Lacoste_Polo_Shirt.jpg",
            "Quercus acuta, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:Vintage_90%27s_Lacoste_Polo_Shirt.jpg"
        ),
        "lv501" to ProductImage(
            "https://upload.wikimedia.org/wikipedia/commons/6/62/Photo_%C3%A9tiquette_Levi%27s_501.jpg",
            "Ludovic Glucksman, CC BY 1.0",
            "https://commons.wikimedia.org/wiki/File:Photo_%C3%A9tiquette_Levi%27s_501.jpg"
        ),
        "acne1996" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/0/04/Acne_Jeans_Nye_cowboybukser.jpg/960px-Acne_Jeans_Nye_cowboybukser.jpg",
            "Jane Mejdahl from Copenhagen, Denmark, CC BY-SA 2.0",
            "https://commons.wikimedia.org/wiki/File:Acne_Jeans_Nye_cowboybukser.jpg"
        ),
        "uatech" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/1/16/Under_Armour_T-Shirt_%28Blue%29.jpg/960px-Under_Armour_T-Shirt_%28Blue%29.jpg",
            "ARitchie10, CC BY-SA 3.0",
            "https://commons.wikimedia.org/wiki/File:Under_Armour_T-Shirt_(Blue).jpg"
        ),
        "jetset" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/8/8f/Michael_Kors_Jet_Set_Travel_Shopper_30H1GTVT2L_Kalbsleder_schwarz_%284%29_%2816902757705%29.jpg/960px-Michael_Kors_Jet_Set_Travel_Shopper_30H1GTVT2L_Kalbsleder_schwarz_%284%29_%2816902757705%29.jpg",
            "SPERA.de Designerschuhe, Taschen und Accessoire…, CC BY 2.0",
            "https://commons.wikimedia.org/wiki/File:Michael_Kors_Jet_Set_Travel_Shopper_30H1GTVT2L_Kalbsleder_schwarz_(4)_(16902757705).jpg"
        ),
        "kanken" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/8/86/Fjallraven_Kanken_backpack_%28Unsplash%29.jpg/960px-Fjallraven_Kanken_backpack_%28Unsplash%29.jpg",
            "Mitchell Orr mitchorr, CC0",
            "https://commons.wikimedia.org/wiki/File:Fjallraven_Kanken_backpack_(Unsplash).jpg"
        ),
        "littleamerica" to ProductImage(
            "https://upload.wikimedia.org/wikipedia/commons/c/c6/Herschel_Supply_Co._backpack.jpg",
            "Alberto Ziveri, CC BY 2.0",
            "https://commons.wikimedia.org/wiki/File:Herschel_Supply_Co._backpack.jpg"
        ),
        "59fifty" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/1/15/2024_World_Series_Los_Angeles_Dodgers_and_New_York_Yankees_New_Era_59Fifty_caps_NEW_ERA_SHIBUYA_2024%E5%B9%B411%E6%9C%8812%E6%97%A5%E3%81%AE%E6%B8%8B%E8%B0%B7_202411121314_IMG_9099.jpg/960px-2024_World_Series_Los_Angeles_Dodgers_and_New_York_Yankees_New_Era_59Fifty_caps_NEW_ERA_SHIBUYA_2024%E5%B9%B411%E6%9C%8812%E6%97%A5%E3%81%AE%E6%B8%8B%E8%B0%B7_202411121314_IMG_9099.jpg",
            "ウィ貴公子, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:2024_World_Series_Los_Angeles_Dodgers_and_New_York_Yankees_New_Era_59Fifty_caps_NEW_ERA_SHIBUYA_2024%E5%B9%B411%E6%9C%8812%E6%97%A5%E3%81%AE%E6%B8%8B%E8%B0%B7_202411121314_IMG_9099.jpg"
        ),
        "clubcap" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/a/a9/Pet%2C_merk_Nike%2C_geheel_wit_met_zilverkleurig_Nike_logo%2C_objectnr_87415-1.JPG/960px-Pet%2C_merk_Nike%2C_geheel_wit_met_zilverkleurig_Nike_logo%2C_objectnr_87415-1.JPG",
            "Nike, CC BY-SA 3.0",
            "https://commons.wikimedia.org/wiki/File:Pet,_merk_Nike,_geheel_wit_met_zilverkleurig_Nike_logo,_objectnr_87415-1.JPG"
        ),
        "aviator" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/4b/RayBanAviator.jpg/960px-RayBanAviator.jpg",
            "Rich Niewiroski Jr, CC BY 2.5",
            "https://commons.wikimedia.org/wiki/File:RayBanAviator.jpg"
        ),
        "cubanlink" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/f/f1/Bigcurbchain2.jpg/330px-Bigcurbchain2.jpg",
            "Asarelah, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:Bigcurbchain2.jpg"
        ),
        "rope" to ProductImage(
            "https://upload.wikimedia.org/wikipedia/commons/e/eb/Gold-hollow-rope-necklace%2C_cropped.webp",
            "Helpka, CC BY 4.0",
            "https://commons.wikimedia.org/wiki/File:Gold-hollow-rope-necklace,_cropped.webp"
        ),
        "figaro" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/b/b4/Figarochain.jpeg/960px-Figarochain.jpeg",
            "Lurpino, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:Figarochain.jpeg"
        ),
        "curb" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/c/c6/Curb_chain_in_sterling_silver.jpg/960px-Curb_chain_in_sterling_silver.jpg",
            "W.carter, CC BY 4.0",
            "https://commons.wikimedia.org/wiki/File:Curb_chain_in_sterling_silver.jpg"
        ),
        "pandorabr" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/b/b4/PandoraBracelet.jpg/960px-PandoraBracelet.jpg",
            "PageantUpdater, CC BY-SA 3.0",
            "https://commons.wikimedia.org/wiki/File:PandoraBracelet.jpg"
        ),
        "tennisbracelet" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/8/84/18K_Yellow_Gold_Tennis_Bracelet.jpg/960px-18K_Yellow_Gold_Tennis_Bracelet.jpg",
            "Hokbok.com, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:18K_Yellow_Gold_Tennis_Bracelet.jpg"
        ),
        "dwatch" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/2/23/Daniel-wellington-watch-review.jpg/960px-Daniel-wellington-watch-review.jpg",
            "DONGHODW, CC BY-SA 2.5",
            "https://commons.wikimedia.org/wiki/File:Daniel-wellington-watch-review.jpg"
        ),
        "seiko5" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/f/f6/Seiko_5_Sports_SNZH53K1.jpg/960px-Seiko_5_Sports_SNZH53K1.jpg",
            "Daniel Zimmermann, CC BY 2.0",
            "https://commons.wikimedia.org/wiki/File:Seiko_5_Sports_SNZH53K1.jpg"
        ),
        "ga2100" to ProductImage(
            "https://upload.wikimedia.org/wikipedia/commons/0/09/CasiOak_GA-2100_MOD.jpg",
            "ShoakWave, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:CasiOak_GA-2100_MOD.jpg"
        ),
        "prx" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/3/39/Tissot_PRX_35mm.jpg/960px-Tissot_PRX_35mm.jpg",
            "Soulreaper, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:Tissot_PRX_35mm.jpg"
        ),
        "khakifield" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/4a/Hamilton_Khaki_Field_Mechanical_39.jpg/960px-Hamilton_Khaki_Field_Mechanical_39.jpg",
            "Giordano Tonelli, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:Hamilton_Khaki_Field_Mechanical_39.jpg"
        ),
        "qtimex" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/3/38/Timex_Q_Reissue_ref._TW2V32100.jpg/960px-Timex_Q_Reissue_ref._TW2V32100.jpg",
            "EMore98, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:Timex_Q_Reissue_ref._TW2V32100.jpg"
        ),
        "formula1" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/0/0d/Tag_Heuer_Formula_1_Calibre_5_Automatic_%28WAZ2011.BA0842%29.jpg/960px-Tag_Heuer_Formula_1_Calibre_5_Automatic_%28WAZ2011.BA0842%29.jpg",
            "사나운, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:Tag_Heuer_Formula_1_Calibre_5_Automatic_(WAZ2011.BA0842).jpg"
        ),
        "applewatchse" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/d/da/Watch_SE_%282nd_generation%29.jpg/960px-Watch_SE_%282nd_generation%29.jpg",
            "茅野ふたば, CC BY-SA 4.0",
            "https://commons.wikimedia.org/wiki/File:Watch_SE_(2nd_generation).jpg"
        ),
        "fr265" to ProductImage(
            "https://thumb.wikimedia.org/wikipedia/commons/thumb/f/f4/Forerunner_265.jpg/960px-Forerunner_265.jpg",
            "3r1ccc, CC0",
            "https://commons.wikimedia.org/wiki/File:Forerunner_265.jpg"
        )
    )

    val ids: Set<String> get() = byId.keys

    operator fun get(productId: String): ProductImage? = byId[productId]
}
