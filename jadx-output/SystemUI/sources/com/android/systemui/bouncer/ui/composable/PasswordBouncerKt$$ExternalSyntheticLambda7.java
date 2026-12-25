package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.focus.FocusRequester;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PasswordBouncerKt$$ExternalSyntheticLambda7 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ PasswordBouncerKt$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ContentScope contentScope = (ContentScope) this.f$0;
                Function2 function2 = (Function2) this.f$1;
                int i = this.f$2;
                ((Integer) obj2).intValue();
                PasswordBouncerKt.DisableSoftKeyboardWhenNotVisible(contentScope, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                FocusRequester focusRequester = (FocusRequester) this.f$0;
                PasswordBouncerViewModel passwordBouncerViewModel = (PasswordBouncerViewModel) this.f$1;
                int i2 = this.f$2;
                ((Integer) obj2).intValue();
                PasswordBouncerKt.RequestFocus(focusRequester, passwordBouncerViewModel, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
