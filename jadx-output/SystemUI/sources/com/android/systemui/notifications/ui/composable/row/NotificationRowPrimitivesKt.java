package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.theme.AndroidColorScheme;
import com.android.compose.theme.AndroidColorSchemeKt;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NotificationRowPrimitivesKt {
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BundleIcon(java.lang.Integer r16, boolean r17, androidx.compose.ui.Modifier r18, androidx.compose.runtime.Composer r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.row.NotificationRowPrimitivesKt.BundleIcon(java.lang.Integer, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* renamed from: Chevron-cf5BqRc, reason: not valid java name */
    public static final void m6164Chevroncf5BqRc(ContentScope contentScope, boolean z, long j, Modifier modifier, Composer composer, int i) {
        int i2;
        ContentScope contentScope2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1560805051);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1560805051, i2, -1, "com.android.systemui.notifications.ui.composable.row.Chevron (NotificationRowPrimitives.kt:158)");
            }
            ElementKey chevron = NotificationRowPrimitives$Elements.INSTANCE.getChevron();
            NotificationRowPrimitivesKt$$ExternalSyntheticLambda2 notificationRowPrimitivesKt$$ExternalSyntheticLambda2 = new NotificationRowPrimitivesKt$$ExternalSyntheticLambda2();
            notificationRowPrimitivesKt$$ExternalSyntheticLambda2.f$0 = z;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda2.f$1 = j;
            VarHandle.storeStoreFence();
            contentScope2 = contentScope;
            modifier2 = modifier;
            contentScope2.ElementWithValues(chevron, modifier2, ComposableLambdaKt.rememberComposableLambda(-1114857226, true, notificationRowPrimitivesKt$$ExternalSyntheticLambda2, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 6) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 390 | ((i2 << 9) & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            contentScope2 = contentScope;
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            NotificationRowPrimitivesKt$$ExternalSyntheticLambda3 notificationRowPrimitivesKt$$ExternalSyntheticLambda3 = new NotificationRowPrimitivesKt$$ExternalSyntheticLambda3();
            notificationRowPrimitivesKt$$ExternalSyntheticLambda3.f$0 = contentScope2;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda3.f$1 = z;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda3.f$2 = j;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda3.f$3 = modifier2;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda3.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(notificationRowPrimitivesKt$$ExternalSyntheticLambda3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ExpansionControl(com.android.compose.animation.scene.ContentScope r37, boolean r38, java.lang.Integer r39, androidx.compose.ui.Modifier r40, androidx.compose.runtime.Composer r41, int r42, int r43) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.row.NotificationRowPrimitivesKt.ExpansionControl(com.android.compose.animation.scene.ContentScope, boolean, java.lang.Integer, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void PillBackground(ContentScope contentScope, Modifier modifier, Composer composer, int i) {
        int i2;
        ContentScope contentScope2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(521805410);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(521805410, i2, -1, "com.android.systemui.notifications.ui.composable.row.PillBackground (NotificationRowPrimitives.kt:141)");
            }
            long jM5008getSurfaceEffect30d7_KjU = ((AndroidColorScheme) composerStartRestartGroup.consume(AndroidColorSchemeKt.getLocalAndroidColorScheme())).m5008getSurfaceEffect30d7_KjU();
            ElementKey pillBackground = NotificationRowPrimitives$Elements.INSTANCE.getPillBackground();
            NotificationRowPrimitivesKt$$ExternalSyntheticLambda4 notificationRowPrimitivesKt$$ExternalSyntheticLambda4 = new NotificationRowPrimitivesKt$$ExternalSyntheticLambda4();
            notificationRowPrimitivesKt$$ExternalSyntheticLambda4.f$0 = jM5008getSurfaceEffect30d7_KjU;
            VarHandle.storeStoreFence();
            contentScope2 = contentScope;
            modifier2 = modifier;
            contentScope2.ElementWithValues(pillBackground, modifier2, ComposableLambdaKt.rememberComposableLambda(-1166912559, true, notificationRowPrimitivesKt$$ExternalSyntheticLambda4, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 390 | ((i2 << 9) & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            contentScope2 = contentScope;
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            NotificationRowPrimitivesKt$$ExternalSyntheticLambda5 notificationRowPrimitivesKt$$ExternalSyntheticLambda5 = new NotificationRowPrimitivesKt$$ExternalSyntheticLambda5();
            notificationRowPrimitivesKt$$ExternalSyntheticLambda5.f$0 = contentScope2;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda5.f$1 = modifier2;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda5.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(notificationRowPrimitivesKt$$ExternalSyntheticLambda5);
        }
    }
}
