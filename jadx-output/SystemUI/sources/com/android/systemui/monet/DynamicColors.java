package com.android.systemui.monet;

import android.util.Pair;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import com.google.ux.material.libmonet.dynamiccolor.MaterialDynamicColors;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class DynamicColors {
    public static List generatePaletteColors(List list) {
        return (List) list.stream().flatMap(new DynamicColors$$ExternalSyntheticLambda0(7)).collect(Collectors.toList());
    }

    public static List generateSysUINames(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DynamicColor dynamicColor = (DynamicColor) ((Supplier) it.next()).get();
            String str = dynamicColor.name;
            if (str.contains("_palette_key_color")) {
                str = "palette_key_color_" + str.replace("_palette_key_color", "");
            }
            arrayList.add(new Pair(str, dynamicColor));
        }
        arrayList.sort(Comparator.comparing(new DynamicColors$$ExternalSyntheticLambda0(5)));
        return arrayList;
    }

    public static List<Pair<String, DynamicColor>> getAllAccentPalette() {
        return generatePaletteColors(Arrays.asList(new Pair("accent1", new DynamicColors$$ExternalSyntheticLambda0(0)), new Pair("accent2", new DynamicColors$$ExternalSyntheticLambda0(1)), new Pair("accent3", new DynamicColors$$ExternalSyntheticLambda0(2))));
    }

    public static List<Pair<String, DynamicColor>> getAllDynamicColorsMapped() {
        return generateSysUINames(new MaterialDynamicColors().allDynamicColors().stream().filter(new DynamicColors$$ExternalSyntheticLambda3(0)).toList());
    }

    public static List<Pair<String, DynamicColor>> getAllErrorPalette() {
        return generatePaletteColors(Arrays.asList(new Pair(LockScreenStatisticUtil.REPORT_ERROR, new DynamicColors$$ExternalSyntheticLambda0(6))));
    }

    public static List<Pair<String, DynamicColor>> getAllNeutralPalette() {
        return generatePaletteColors(Arrays.asList(new Pair("neutral1", new DynamicColors$$ExternalSyntheticLambda0(3)), new Pair("neutral2", new DynamicColors$$ExternalSyntheticLambda0(4))));
    }

    public static List<Pair<String, DynamicColor>> getCustomColorsMapped() {
        CustomDynamicColors customDynamicColors = new CustomDynamicColors();
        customDynamicColors.mMdc = new MaterialDynamicColors();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda1 = new CustomDynamicColors$$ExternalSyntheticLambda1(0);
        customDynamicColors$$ExternalSyntheticLambda1.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda12 = new CustomDynamicColors$$ExternalSyntheticLambda1(3);
        customDynamicColors$$ExternalSyntheticLambda12.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda13 = new CustomDynamicColors$$ExternalSyntheticLambda1(11);
        customDynamicColors$$ExternalSyntheticLambda13.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda14 = new CustomDynamicColors$$ExternalSyntheticLambda1(12);
        customDynamicColors$$ExternalSyntheticLambda14.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda15 = new CustomDynamicColors$$ExternalSyntheticLambda1(13);
        customDynamicColors$$ExternalSyntheticLambda15.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda16 = new CustomDynamicColors$$ExternalSyntheticLambda1(14);
        customDynamicColors$$ExternalSyntheticLambda16.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda17 = new CustomDynamicColors$$ExternalSyntheticLambda1(15);
        customDynamicColors$$ExternalSyntheticLambda17.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda18 = new CustomDynamicColors$$ExternalSyntheticLambda1(16);
        customDynamicColors$$ExternalSyntheticLambda18.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda19 = new CustomDynamicColors$$ExternalSyntheticLambda1(17);
        customDynamicColors$$ExternalSyntheticLambda19.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda110 = new CustomDynamicColors$$ExternalSyntheticLambda1(18);
        customDynamicColors$$ExternalSyntheticLambda110.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda111 = new CustomDynamicColors$$ExternalSyntheticLambda1(19);
        customDynamicColors$$ExternalSyntheticLambda111.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda112 = new CustomDynamicColors$$ExternalSyntheticLambda1(20);
        customDynamicColors$$ExternalSyntheticLambda112.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda113 = new CustomDynamicColors$$ExternalSyntheticLambda1(21);
        customDynamicColors$$ExternalSyntheticLambda113.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda114 = new CustomDynamicColors$$ExternalSyntheticLambda1(22);
        customDynamicColors$$ExternalSyntheticLambda114.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda115 = new CustomDynamicColors$$ExternalSyntheticLambda1(23);
        customDynamicColors$$ExternalSyntheticLambda115.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda116 = new CustomDynamicColors$$ExternalSyntheticLambda1(24);
        customDynamicColors$$ExternalSyntheticLambda116.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda117 = new CustomDynamicColors$$ExternalSyntheticLambda1(25);
        customDynamicColors$$ExternalSyntheticLambda117.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda118 = new CustomDynamicColors$$ExternalSyntheticLambda1(26);
        customDynamicColors$$ExternalSyntheticLambda118.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda119 = new CustomDynamicColors$$ExternalSyntheticLambda1(1);
        customDynamicColors$$ExternalSyntheticLambda119.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda120 = new CustomDynamicColors$$ExternalSyntheticLambda1(2);
        customDynamicColors$$ExternalSyntheticLambda120.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda121 = new CustomDynamicColors$$ExternalSyntheticLambda1(4);
        customDynamicColors$$ExternalSyntheticLambda121.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda122 = new CustomDynamicColors$$ExternalSyntheticLambda1(5);
        customDynamicColors$$ExternalSyntheticLambda122.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda123 = new CustomDynamicColors$$ExternalSyntheticLambda1(6);
        customDynamicColors$$ExternalSyntheticLambda123.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda124 = new CustomDynamicColors$$ExternalSyntheticLambda1(7);
        customDynamicColors$$ExternalSyntheticLambda124.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda125 = new CustomDynamicColors$$ExternalSyntheticLambda1(8);
        customDynamicColors$$ExternalSyntheticLambda125.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda126 = new CustomDynamicColors$$ExternalSyntheticLambda1(9);
        customDynamicColors$$ExternalSyntheticLambda126.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        CustomDynamicColors$$ExternalSyntheticLambda1 customDynamicColors$$ExternalSyntheticLambda127 = new CustomDynamicColors$$ExternalSyntheticLambda1(10);
        customDynamicColors$$ExternalSyntheticLambda127.f$0 = customDynamicColors;
        VarHandle.storeStoreFence();
        List listAsList = Arrays.asList(customDynamicColors$$ExternalSyntheticLambda1, customDynamicColors$$ExternalSyntheticLambda12, customDynamicColors$$ExternalSyntheticLambda13, customDynamicColors$$ExternalSyntheticLambda14, customDynamicColors$$ExternalSyntheticLambda15, customDynamicColors$$ExternalSyntheticLambda16, customDynamicColors$$ExternalSyntheticLambda17, customDynamicColors$$ExternalSyntheticLambda18, customDynamicColors$$ExternalSyntheticLambda19, customDynamicColors$$ExternalSyntheticLambda110, customDynamicColors$$ExternalSyntheticLambda111, customDynamicColors$$ExternalSyntheticLambda112, customDynamicColors$$ExternalSyntheticLambda113, customDynamicColors$$ExternalSyntheticLambda114, customDynamicColors$$ExternalSyntheticLambda115, customDynamicColors$$ExternalSyntheticLambda116, customDynamicColors$$ExternalSyntheticLambda117, customDynamicColors$$ExternalSyntheticLambda118, customDynamicColors$$ExternalSyntheticLambda119, customDynamicColors$$ExternalSyntheticLambda120, customDynamicColors$$ExternalSyntheticLambda121, customDynamicColors$$ExternalSyntheticLambda122, customDynamicColors$$ExternalSyntheticLambda123, customDynamicColors$$ExternalSyntheticLambda124, customDynamicColors$$ExternalSyntheticLambda125, customDynamicColors$$ExternalSyntheticLambda126, customDynamicColors$$ExternalSyntheticLambda127);
        customDynamicColors.allColors = listAsList;
        VarHandle.storeStoreFence();
        return generateSysUINames(listAsList);
    }

    public static List<Pair<String, DynamicColor>> getFixedColorsMapped() {
        return generateSysUINames(new MaterialDynamicColors().allDynamicColors().stream().filter(new DynamicColors$$ExternalSyntheticLambda3(1)).toList());
    }
}
