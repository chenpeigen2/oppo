package com.android.systemui.qs.panels.ui.viewmodel;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.Switch;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.state.ToggleableStateKt;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.tileimpl.SubtitleArrayMapping;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TileUiStateKt {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.android.systemui.qs.panels.ui.viewmodel.IconProvider toIconProvider(com.android.systemui.plugins.qs.QSTile.State r4) {
        /*
            com.android.systemui.plugins.qs.QSTile$Icon r0 = r4.icon
            if (r0 == 0) goto L30
            com.android.systemui.qs.panels.ui.viewmodel.IconProvider$ConstantIcon r1 = new com.android.systemui.qs.panels.ui.viewmodel.IconProvider$ConstantIcon
            boolean r2 = r0 instanceof com.android.systemui.qs.tileimpl.QSTileImpl.DrawableIconWithRes
            r3 = 0
            if (r2 == 0) goto Le
            com.android.systemui.qs.tileimpl.QSTileImpl$DrawableIconWithRes r0 = (com.android.systemui.qs.tileimpl.QSTileImpl.DrawableIconWithRes) r0
            goto Lf
        Le:
            r0 = r3
        Lf:
            if (r0 == 0) goto L27
            android.graphics.drawable.Drawable r2 = r0.mDrawable
            android.graphics.drawable.Drawable$ConstantState r2 = r2.getConstantState()
            if (r2 == 0) goto L24
            com.android.systemui.qs.tileimpl.QSTileImpl$DrawableIconWithRes r3 = new com.android.systemui.qs.tileimpl.QSTileImpl$DrawableIconWithRes
            android.graphics.drawable.Drawable r2 = r2.newDrawable()
            int r0 = r0.mId
            r3.<init>(r2, r0)
        L24:
            if (r3 == 0) goto L27
            goto L29
        L27:
            com.android.systemui.plugins.qs.QSTile$Icon r3 = r4.icon
        L29:
            r3.getClass()
            r1.<init>(r3)
            return r1
        L30:
            java.util.function.Supplier<com.android.systemui.plugins.qs.QSTile$Icon> r4 = r4.iconSupplier
            if (r4 == 0) goto L3a
            com.android.systemui.qs.panels.ui.viewmodel.IconProvider$IconSupplier r0 = new com.android.systemui.qs.panels.ui.viewmodel.IconProvider$IconSupplier
            r0.<init>(r4)
            return r0
        L3a:
            com.android.systemui.qs.panels.ui.viewmodel.IconProvider$Empty r4 = com.android.systemui.qs.panels.ui.viewmodel.IconProvider.Empty.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.viewmodel.TileUiStateKt.toIconProvider(com.android.systemui.plugins.qs.QSTile$State):com.android.systemui.qs.panels.ui.viewmodel.IconProvider");
    }

    public static final TileUiState toUiState(QSTile.State state, Resources resources) {
        ToggleableState ToggleableState;
        String string;
        String string2;
        String string3;
        int iM4074getButtono7Vup1c = (!Intrinsics.areEqual(state.expandedAccessibilityClassName, Switch.class.getName()) || state.handlesSecondaryClick) ? Role.Companion.m4074getButtono7Vup1c() : Role.Companion.m4080getSwitcho7Vup1c();
        StringBuilder sb = new StringBuilder();
        Role.Companion companion = Role.Companion;
        String str = (iM4074getButtono7Vup1c == companion.m4080getSwitcho7Vup1c() || state.state == 0 || state.handlesSecondaryClick) ? resources.getStringArray(SubtitleArrayMapping.INSTANCE.getSubtitleId(state.spec))[state.state] : "";
        CharSequence secondaryLabel = state.getSecondaryLabel(state.state == 0 ? str : "");
        if (!TextUtils.isEmpty(str)) {
            sb.append((CharSequence) str);
        }
        if (state.disabledByPolicy && state.state != 0) {
            sb.append(", ");
            sb.append(resources.getStringArray(SubtitleArrayMapping.INSTANCE.getSubtitleId(state.spec))[0]);
        }
        if (!TextUtils.isEmpty(state.stateDescription)) {
            CharSequence charSequence = state.stateDescription;
            charSequence.getClass();
            if (!StringsKt__StringsKt.contains((CharSequence) sb, charSequence, false)) {
                sb.append(", ");
                sb.append(state.stateDescription);
            }
        }
        if (iM4074getButtono7Vup1c == companion.m4080getSwitcho7Vup1c() || state.handlesSecondaryClick) {
            ToggleableState = ToggleableStateKt.ToggleableState(state.state == 2);
        } else {
            ToggleableState = null;
        }
        CharSequence charSequence2 = state.label;
        String str2 = (charSequence2 == null || (string3 = charSequence2.toString()) == null) ? "" : string3;
        String str3 = (secondaryLabel == null || (string2 = secondaryLabel.toString()) == null) ? "" : string2;
        int i = state.disabledByPolicy ? 0 : state.state;
        boolean z = state.handlesLongClick;
        boolean z2 = state.handlesSecondaryClick;
        Drawable drawable = state.sideViewCustomDrawable;
        boolean z3 = state.state != 0;
        CharSequence charSequence3 = state.contentDescription;
        if (charSequence3 == null || (string = charSequence3.toString()) == null) {
            CharSequence charSequence4 = state.label;
            string = charSequence4 != null ? charSequence4.toString() : "";
        }
        return new TileUiState(str2, str3, i, z3, z, z2, drawable, new AccessibilityUiState(string, sb.toString(), iM4074getButtono7Vup1c, ToggleableState, state.disabledByPolicy ? resources.getString(R.string.accessibility_tile_disabled_by_policy_action_description) : null));
    }
}
