package com.android.systemui.compose.modifiers;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import com.oplus.systemui.biometrics.ui.binder.OplusBiometricFallbackListAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class SysuiTestTagKt {
    private static final Modifier TestTagAsResourceIdModifier = SemanticsModifierKt.semantics(Modifier.Companion, false, new SysuiTestTagKt$$ExternalSyntheticLambda0());

    public static final String resIdToTestTag(String str) {
        return FileProvider$$ExternalSyntheticOutline0.m(OplusBiometricFallbackListAdapter.SYSUI_RES_PACKAGE_PREFIX, str);
    }

    public static final Modifier sysUiResTagContainer(Modifier modifier) {
        return modifier.then(TestTagAsResourceIdModifier);
    }

    public static final Modifier sysuiResTag(Modifier modifier, String str) {
        return TestTagKt.testTag(modifier, resIdToTestTag(str));
    }
}
