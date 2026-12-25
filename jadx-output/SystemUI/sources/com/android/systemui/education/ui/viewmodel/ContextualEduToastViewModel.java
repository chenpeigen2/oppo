package com.android.systemui.education.ui.viewmodel;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ContextualEduToastViewModel extends ContextualEduContentViewModel {
    public final int icon;
    private final String message;
    public final int userId;

    public ContextualEduToastViewModel(String str, int i, int i2) {
        super(i2);
        this.message = str;
        this.icon = i;
        this.userId = i2;
    }

    public final String component1() {
        return this.message;
    }

    public final ContextualEduToastViewModel copy(String str, int i, int i2) {
        return new ContextualEduToastViewModel(str, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContextualEduToastViewModel)) {
            return false;
        }
        ContextualEduToastViewModel contextualEduToastViewModel = (ContextualEduToastViewModel) obj;
        return Intrinsics.areEqual(this.message, contextualEduToastViewModel.message) && this.icon == contextualEduToastViewModel.icon && this.userId == contextualEduToastViewModel.userId;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final String getMessage() {
        return this.message;
    }

    @Override // com.android.systemui.education.ui.viewmodel.ContextualEduContentViewModel
    public int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.userId) + MonoSpline$$ExternalSyntheticOutline0.m(this.icon, this.message.hashCode() * 31, 31);
    }

    public String toString() {
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.userId, ")", ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.icon, "ContextualEduToastViewModel(message=", this.message, ", icon=", ", userId="));
    }
}
