# طائر السريع الملكي (SwiftBirdRoyal)

مود ماين كرافت Fabric مولّد آلياً بواسطة موقع مولّد المودات (ملف واحد بلا خوادم).

## المواصفات
- إصدار ماين كرافت: **1.21.1** (Java 21)
- Fabric Loader: 0.20.1 — Loom: 1.20.2 — Fabric API: 0.116.19+1.21.1
- mappings: موانغ الرسمية عبر loom.officialMojangMappings()
- معرّف المود: `my_creatures` — الكائن: `my_creatures:c5_bird_9`
- الحركة: بدون GeckoLib — المجسم ثابت

## الاستخدام في اللعبة
1. بيضة الاستدعاء في تبويب بيض الاستدعاء الإبداعي: `/give @s my_creatures:c5_bird_9_spawn_egg`
2. استدعاء مباشر: `/summon my_creatures:c5_bird_9`

## البناء محلياً
```
./gradlew build
```
الناتج: `build/libs/my_creatures-1.0.0.jar`

## البناء عبر GitHub Actions
أي push يشغّل workflow يبني المود وينشر Release باسم `build-<رقم>` مرفقاً فيه الـ jar.

## ملاحظة قواعد الظهور (26.2/26.4 فقط)
في إصدارات 26.x أصبح SpawnPlacements.register داخلياً (private) ولا يوجد بديل في Fabric API 0.161+،
لذلك الظهور الطبيعي يُسجل عبر BiomeModifications.addSpawn فقط (بيومات/وزن/حجم مجموعة).
فلاتر الإضاءة/الارتفاع/الليل الموجودة في هدف 1.21.1 غير قابلة للتسجيل هنا.

## الرخصة
MIT — سلوك الكود. الأصول المدمجة برخصة CC0-1.0.
