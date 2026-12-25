package com.android.systemui.qs.tiles.base.domain.model;

import android.os.UserHandle;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSTileInput {
    private final QSTileUserAction action;
    public final Object data;
    private final UserHandle user;

    public QSTileInput(UserHandle userHandle, QSTileUserAction qSTileUserAction, Object obj) {
        this.user = userHandle;
        this.action = qSTileUserAction;
        this.data = obj;
    }

    public final UserHandle component1() {
        return this.user;
    }

    public final QSTileUserAction component2() {
        return this.action;
    }

    public final QSTileInput copy(UserHandle userHandle, QSTileUserAction qSTileUserAction, Object obj) {
        return new QSTileInput(userHandle, qSTileUserAction, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QSTileInput)) {
            return false;
        }
        QSTileInput qSTileInput = (QSTileInput) obj;
        return Intrinsics.areEqual(this.user, qSTileInput.user) && Intrinsics.areEqual(this.action, qSTileInput.action) && Intrinsics.areEqual(this.data, qSTileInput.data);
    }

    public final QSTileUserAction getAction() {
        return this.action;
    }

    public final Object getData() {
        return this.data;
    }

    public final UserHandle getUser() {
        return this.user;
    }

    public final int hashCode() {
        int iHashCode = (this.action.hashCode() + (this.user.hashCode() * 31)) * 31;
        Object obj = this.data;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        UserHandle userHandle = this.user;
        QSTileUserAction qSTileUserAction = this.action;
        StringBuilder sb = new StringBuilder("QSTileInput(user=");
        sb.append(userHandle);
        sb.append(", action=");
        sb.append(qSTileUserAction);
        sb.append(", data=");
        return PersistentOrderedMapBuilderLinksIterator$$ExternalSyntheticOutline0.m(sb, this.data, ")");
    }
}
