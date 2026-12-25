package com.android.systemui.util.ui.compose;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.compose.LottieDynamicProperties;
import com.airbnb.lottie.compose.LottieDynamicPropertiesKt;
import com.airbnb.lottie.compose.LottieDynamicProperty;
import com.android.systemui.log.table.TableChange;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LottieColorUtils {
    public static final LottieColorUtils INSTANCE = new LottieColorUtils();

    public final LottieDynamicProperties getDynamicProperties(boolean z, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2142202096, i, -1, "com.android.systemui.util.ui.compose.LottieColorUtils.getDynamicProperties (LottieColorUtils.kt:43)");
        }
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        ArrayList arrayList = new ArrayList();
        Map map = com.android.settingslib.widget.LottieColorUtils.DARK_TO_LIGHT_THEME_COLOR_MAP;
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            composer.startReplaceGroup(574638610);
        } else {
            composer.startReplaceGroup(-1366869789);
            Map map2 = com.android.settingslib.widget.LottieColorUtils.DARK_TO_LIGHT_THEME_COLOR_MAP;
            ArrayList arrayList2 = new ArrayList(map2.size());
            for (Map.Entry entry : map2.entrySet()) {
                String str = (String) entry.getKey();
                Integer num = (Integer) entry.getValue();
                num.getClass();
                int color = context.getColor(num.intValue());
                ColorFilter colorFilter = LottieProperty.COLOR_FILTER;
                PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_ATOP);
                str.getClass();
                arrayList2.add(LottieDynamicPropertiesKt.rememberLottieDynamicProperty((PorterDuffColorFilter) colorFilter, porterDuffColorFilter, new String[]{TableChange.IS_INITIAL_PREFIX, str, TableChange.IS_INITIAL_PREFIX}, composer, 6));
            }
            arrayList.addAll(arrayList2);
        }
        composer.endReplaceGroup();
        if (z) {
            composer.startReplaceGroup(-1366850310);
            Map map3 = com.android.settingslib.widget.LottieColorUtils.MATERIAL_COLOR_MAP;
            ArrayList arrayList3 = new ArrayList(map3.size());
            for (Map.Entry entry2 : map3.entrySet()) {
                String str2 = (String) entry2.getKey();
                Integer num2 = (Integer) entry2.getValue();
                num2.getClass();
                int color2 = context.getColor(num2.intValue());
                ColorFilter colorFilter2 = LottieProperty.COLOR_FILTER;
                PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(color2, PorterDuff.Mode.SRC_ATOP);
                str2.getClass();
                arrayList3.add(LottieDynamicPropertiesKt.rememberLottieDynamicProperty((PorterDuffColorFilter) colorFilter2, porterDuffColorFilter2, new String[]{TableChange.IS_INITIAL_PREFIX, str2, TableChange.IS_INITIAL_PREFIX}, composer, 6));
            }
            arrayList.addAll(arrayList3);
        } else {
            composer.startReplaceGroup(574638610);
        }
        composer.endReplaceGroup();
        LottieDynamicProperty[] lottieDynamicPropertyArr = (LottieDynamicProperty[]) arrayList.toArray(new LottieDynamicProperty[0]);
        LottieDynamicProperties lottieDynamicPropertiesRememberLottieDynamicProperties = LottieDynamicPropertiesKt.rememberLottieDynamicProperties((LottieDynamicProperty[]) Arrays.copyOf(lottieDynamicPropertyArr, lottieDynamicPropertyArr.length), composer, 8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return lottieDynamicPropertiesRememberLottieDynamicProperties;
    }
}
