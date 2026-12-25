package androidx.compose.foundation.text.contextmenu.internal;

import android.content.Context;
import androidx.compose.foundation.contextmenu.ContextMenuSpec;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider;
import androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProviderKt;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProviderKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.PainterModifierKt;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.window.PopupProperties;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DefaultTextContextMenuDropdownProvider_androidKt {
    private static final PopupProperties DefaultPopupProperties = new PopupProperties(true, 30);

    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DefaultTextContextMenuDropdown(androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession r8, androidx.compose.foundation.text.contextmenu.data.TextContextMenuData r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            r0 = 1904307118(0x71816bae, float:1.2817198E30)
            androidx.compose.runtime.Composer r4 = r10.startRestartGroup(r0)
            boolean r10 = r4.changed(r8)
            r1 = 4
            if (r10 == 0) goto L10
            r10 = r1
            goto L11
        L10:
            r10 = 2
        L11:
            r10 = r10 | r11
            boolean r11 = r4.changedInstance(r9)
            if (r11 == 0) goto L1b
            r11 = 32
            goto L1d
        L1b:
            r11 = 16
        L1d:
            r10 = r10 | r11
            r11 = r10 & 19
            r2 = 18
            r3 = 0
            r7 = 1
            if (r11 == r2) goto L28
            r11 = r7
            goto L29
        L28:
            r11 = r3
        L29:
            r2 = r10 & 1
            boolean r11 = r4.shouldExecute(r11, r2)
            if (r11 == 0) goto L94
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L3d
            r11 = -1
            java.lang.String r2 = "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:133)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r11, r2)
        L3d:
            r11 = -1009482584(0xffffffffc3d484a8, float:-425.03638)
            r4.startReplaceGroup(r11)
            androidx.compose.runtime.ProvidableCompositionLocal r11 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            java.lang.Object r11 = r4.consume(r11)
            android.content.Context r11 = (android.content.Context) r11
            r4.endReplaceGroup()
            boolean r0 = r4.changedInstance(r9)
            r10 = r10 & 14
            if (r10 == r1) goto L59
            goto L5a
        L59:
            r3 = r7
        L5a:
            r10 = r0 | r3
            boolean r0 = r4.changedInstance(r11)
            r10 = r10 | r0
            java.lang.Object r0 = r4.rememberedValue()
            if (r10 != 0) goto L6f
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r0 != r10) goto L80
        L6f:
            androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda4 r0 = new androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda4
            r0.<init>()
            r0.f$0 = r9
            r0.f$1 = r11
            r0.f$2 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r0)
        L80:
            r3 = r0
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r5 = 0
            r6 = 3
            r1 = 0
            r2 = 0
            androidx.compose.foundation.contextmenu.ContextMenuUiKt.ContextMenuColumnBuilder(r1, r2, r3, r4, r5, r6)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L97
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L97
        L94:
            r4.skipToGroupEnd()
        L97:
            androidx.compose.runtime.ScopeUpdateScope r10 = r4.endRestartGroup()
            if (r10 == 0) goto Lac
            androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda2 r11 = new androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda2
            r11.<init>(r7)
            r11.f$1 = r8
            r11.f$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateScope(r11)
        Lac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdownProvider_androidKt.DefaultTextContextMenuDropdown(androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession, androidx.compose.foundation.text.contextmenu.data.TextContextMenuData, androidx.compose.runtime.Composer, int):void");
    }

    /* renamed from: IconBox-RPmYEkk, reason: not valid java name */
    public static final void m793IconBoxRPmYEkk(int i, long j, Composer composer, int i2) {
        int i3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda8 defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda8;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1240244237);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(j) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1240244237, i3, -1, "androidx.compose.foundation.text.contextmenu.internal.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:166)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            boolean zChanged = ((i3 & 14) == 4) | composerStartRestartGroup.changed(context);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = Integer.valueOf(context.obtainStyledAttributes(new int[]{i}).getResourceId(0, -1));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            int iIntValue = ((Number) objRememberedValue).intValue();
            if (iIntValue == -1) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda8 = new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda8(0);
                    defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda8.f$0 = i;
                    defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda8.f$1 = j;
                    defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda8.f$2 = i2;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda8);
                }
                return;
            }
            Painter painterPainterResource = PainterResources_androidKt.painterResource(iIntValue, composerStartRestartGroup, 0);
            boolean z = (i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 32;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = j == 16 ? null : ColorFilter.Companion.m3036tintxETnrds(j, BlendMode.Companion.m2964getSrcIn0nO6VwU());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            BoxKt.Box(PainterModifierKt.paint$default(SizeKt.m504size3ABfNKs(Modifier.Companion, ContextMenuSpec.INSTANCE.m220getIconSizeD9Ej5fM()), painterPainterResource, null, ContentScale.Companion.getFit(), 0.0f, (ColorFilter) objRememberedValue2, 22), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda8 = new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda8(1);
            defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda8.f$0 = i;
            defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda8.f$1 = j;
            defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda8.f$2 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void OpenContextMenu(androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession r8, androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider r9, kotlin.jvm.functions.Function0 r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdownProvider_androidKt.OpenContextMenu(androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession, androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    public static final void ProvideDefaultTextContextMenuDropdown(Modifier modifier, Function2 function2, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Function2 function22;
        Composer composerStartRestartGroup = composer.startRestartGroup(1392105195);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1392105195, i2, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideDefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:85)");
            }
            modifier2 = modifier;
            function22 = function2;
            BasicTextContextMenuProviderKt.ProvideBasicTextContextMenu(modifier2, TextContextMenuProviderKt.getLocalTextContextMenuDropdownProvider(), ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.INSTANCE.getLambda$636288403$foundation(), function22, composerStartRestartGroup, (i2 & 14) | 432 | ((i2 << 6) & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            function22 = function2;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda11 defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda11 = new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda11();
            defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda11.f$0 = modifier2;
            defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda11.f$1 = function22;
            defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda11.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda11);
        }
    }

    public static final BasicTextContextMenuProvider defaultTextContextMenuDropdown(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1197778906, i, -1, "androidx.compose.foundation.text.contextmenu.internal.defaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:98)");
        }
        BasicTextContextMenuProvider basicTextContextMenuProvider = BasicTextContextMenuProviderKt.basicTextContextMenuProvider(ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.INSTANCE.m792getLambda$1357803046$foundation(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return basicTextContextMenuProvider;
    }

    public static final void ProvideDefaultTextContextMenuDropdown(Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(422095256);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(422095256, i2, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideDefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:71)");
            }
            BasicTextContextMenuProviderKt.ProvideBasicTextContextMenu(TextContextMenuProviderKt.getLocalTextContextMenuDropdownProvider(), ComposableSingletons$DefaultTextContextMenuDropdownProvider_androidKt.INSTANCE.getLambda$129995601$foundation(), function2, composerStartRestartGroup, ((i2 << 6) & 896) | 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda10 defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda10 = new DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda10();
            defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda10.f$0 = function2;
            defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda10.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(defaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda10);
        }
    }
}
