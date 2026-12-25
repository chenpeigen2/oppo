package androidx.compose.material3.internal;

import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.TextStyle;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ProvideContentColorTextStyleKt {
    /* renamed from: ProvideContentColorTextStyle-3J-VO9M, reason: not valid java name */
    public static final void m1934ProvideContentColorTextStyle3JVO9M(long j, TextStyle textStyle, Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-684938728);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(textStyle) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-684938728, i2, -1, "androidx.compose.material3.internal.ProvideContentColorTextStyle (ProvideContentColorTextStyle.kt:38)");
            }
            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(j)), TextKt.getLocalTextStyle().provides(((TextStyle) composerStartRestartGroup.consume(TextKt.getLocalTextStyle())).merge(textStyle))}, function2, composerStartRestartGroup, ((i2 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ProvideContentColorTextStyleKt$$ExternalSyntheticLambda1 provideContentColorTextStyleKt$$ExternalSyntheticLambda1 = new ProvideContentColorTextStyleKt$$ExternalSyntheticLambda1();
            provideContentColorTextStyleKt$$ExternalSyntheticLambda1.f$0 = j;
            provideContentColorTextStyleKt$$ExternalSyntheticLambda1.f$1 = textStyle;
            provideContentColorTextStyleKt$$ExternalSyntheticLambda1.f$2 = function2;
            provideContentColorTextStyleKt$$ExternalSyntheticLambda1.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(provideContentColorTextStyleKt$$ExternalSyntheticLambda1);
        }
    }

    /* renamed from: ProvideContentColorTextStyle-KTwxG1Y, reason: not valid java name */
    public static final void m1935ProvideContentColorTextStyleKTwxG1Y(long j, TextStyle textStyle, ProvidedValue[] providedValueArr, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1730739611);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changed(j) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(textStyle) ? 32 : 16;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
        }
        composerStartRestartGroup.startMovableGroup(-1088419735, Integer.valueOf(providedValueArr.length));
        int i3 = i2 | (composerStartRestartGroup.changed(providedValueArr.length) ? 256 : 0);
        for (ProvidedValue providedValue : providedValueArr) {
            i3 |= (i & 512) == 0 ? composerStartRestartGroup.changed(providedValue) : composerStartRestartGroup.changedInstance(providedValue) ? 256 : 0;
        }
        composerStartRestartGroup.endMovableGroup();
        if ((i3 & 896) == 0) {
            i3 |= 128;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1730739611, i3, -1, "androidx.compose.material3.internal.ProvideContentColorTextStyle (ProvideContentColorTextStyle.kt:60)");
            }
            TextStyle textStyleMerge = ((TextStyle) composerStartRestartGroup.consume(TextKt.getLocalTextStyle())).merge(textStyle);
            SpreadBuilder spreadBuilder = new SpreadBuilder(3);
            spreadBuilder.add(ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(j)));
            spreadBuilder.add(TextKt.getLocalTextStyle().provides(textStyleMerge));
            spreadBuilder.addSpread(providedValueArr);
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue[]) spreadBuilder.list.toArray(new ProvidedValue[spreadBuilder.list.size()]), function2, composerStartRestartGroup, ((i3 >> 6) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ProvideContentColorTextStyleKt$$ExternalSyntheticLambda0 provideContentColorTextStyleKt$$ExternalSyntheticLambda0 = new ProvideContentColorTextStyleKt$$ExternalSyntheticLambda0();
            provideContentColorTextStyleKt$$ExternalSyntheticLambda0.f$0 = j;
            provideContentColorTextStyleKt$$ExternalSyntheticLambda0.f$1 = textStyle;
            provideContentColorTextStyleKt$$ExternalSyntheticLambda0.f$2 = providedValueArr;
            provideContentColorTextStyleKt$$ExternalSyntheticLambda0.f$3 = function2;
            provideContentColorTextStyleKt$$ExternalSyntheticLambda0.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(provideContentColorTextStyleKt$$ExternalSyntheticLambda0);
        }
    }
}
