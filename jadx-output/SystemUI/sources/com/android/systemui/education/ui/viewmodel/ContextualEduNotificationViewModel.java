package com.android.systemui.education.ui.viewmodel;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.contextualeducation.GestureType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ContextualEduNotificationViewModel extends ContextualEduContentViewModel {
    private final GestureType gestureType;
    private final String message;
    private final String title;
    public final int userId;

    public ContextualEduNotificationViewModel(String str, String str2, GestureType gestureType, int i) {
        super(i);
        this.title = str;
        this.message = str2;
        this.gestureType = gestureType;
        this.userId = i;
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.message;
    }

    public final GestureType component3() {
        return this.gestureType;
    }

    public final ContextualEduNotificationViewModel copy(String str, String str2, GestureType gestureType, int i) {
        return new ContextualEduNotificationViewModel(str, str2, gestureType, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContextualEduNotificationViewModel)) {
            return false;
        }
        ContextualEduNotificationViewModel contextualEduNotificationViewModel = (ContextualEduNotificationViewModel) obj;
        return Intrinsics.areEqual(this.title, contextualEduNotificationViewModel.title) && Intrinsics.areEqual(this.message, contextualEduNotificationViewModel.message) && this.gestureType == contextualEduNotificationViewModel.gestureType && this.userId == contextualEduNotificationViewModel.userId;
    }

    public final GestureType getGestureType() {
        return this.gestureType;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // com.android.systemui.education.ui.viewmodel.ContextualEduContentViewModel
    public int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.userId) + ((this.gestureType.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.message)) * 31);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.message;
        GestureType gestureType = this.gestureType;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ContextualEduNotificationViewModel(title=", str, ", message=", str2, ", gestureType=");
        sbM.append(gestureType);
        sbM.append(", userId=");
        sbM.append(this.userId);
        sbM.append(")");
        return sbM.toString();
    }
}
