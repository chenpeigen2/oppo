package com.android.systemui.media.controls.models.player;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusMediaButtonEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusMediaButtonEx";
    public boolean hasCustomAction;
    private List<MediaAction> oplusCustomActions;
    private List<MediaAction> rule0CustomActions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    public OplusMediaButtonEx(boolean z, List<MediaAction> list, List<MediaAction> list2) {
        this.hasCustomAction = z;
        this.oplusCustomActions = list;
        this.rule0CustomActions = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OplusMediaButtonEx copy$default(OplusMediaButtonEx oplusMediaButtonEx, List list, int i) {
        boolean z = oplusMediaButtonEx.hasCustomAction;
        List<MediaAction> list2 = (i & 2) != 0 ? oplusMediaButtonEx.oplusCustomActions : null;
        if ((i & 4) != 0) {
            list = oplusMediaButtonEx.rule0CustomActions;
        }
        return oplusMediaButtonEx.copy(z, list2, list);
    }

    public final List<MediaAction> component2() {
        return this.oplusCustomActions;
    }

    public final List<MediaAction> component3() {
        return this.rule0CustomActions;
    }

    public final OplusMediaButtonEx copy(boolean z, List<MediaAction> list, List<MediaAction> list2) {
        return new OplusMediaButtonEx(z, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusMediaButtonEx)) {
            return false;
        }
        OplusMediaButtonEx oplusMediaButtonEx = (OplusMediaButtonEx) obj;
        return this.hasCustomAction == oplusMediaButtonEx.hasCustomAction && Intrinsics.areEqual(this.oplusCustomActions, oplusMediaButtonEx.oplusCustomActions) && Intrinsics.areEqual(this.rule0CustomActions, oplusMediaButtonEx.rule0CustomActions);
    }

    public final boolean getHasCustomAction() {
        return this.hasCustomAction;
    }

    public final MediaAction getHeartAction() {
        List<MediaAction> list = this.rule0CustomActions;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((MediaAction) next).getMediaActionEx().getHasHeartFromRating() != null) {
                obj = next;
                break;
            }
        }
        return (MediaAction) obj;
    }

    public final List<MediaAction> getOplusCustomActions() {
        return this.oplusCustomActions;
    }

    public final List<MediaAction> getRule0CustomActions() {
        return this.rule0CustomActions;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.hasCustomAction) * 31;
        List<MediaAction> list = this.oplusCustomActions;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<MediaAction> list2 = this.rule0CustomActions;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setHasCustomAction(boolean z) {
        this.hasCustomAction = z;
    }

    public final void setOplusCustomActions(List<MediaAction> list) {
        this.oplusCustomActions = list;
    }

    public final void setRule0CustomActions(List<MediaAction> list) {
        this.rule0CustomActions = list;
    }

    public String toString() {
        boolean z = this.hasCustomAction;
        List<MediaAction> list = this.oplusCustomActions;
        List<MediaAction> list2 = this.rule0CustomActions;
        StringBuilder sb = new StringBuilder("OplusMediaButtonEx(hasCustomAction=");
        sb.append(z);
        sb.append(", oplusCustomActions=");
        sb.append(list);
        sb.append(", rule0CustomActions=");
        return CarZone$$ExternalSyntheticOutline0.m(sb, list2, ")");
    }

    public final OplusMediaButtonEx updateHeartAction(MediaAction mediaAction) {
        Integer numValueOf;
        List<MediaAction> list = this.rule0CustomActions;
        if (list != null) {
            Iterator<MediaAction> it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (it.next().getMediaActionEx().getHasHeartFromRating() != null) {
                    break;
                }
                i++;
            }
            numValueOf = Integer.valueOf(i);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() != -1) {
            List<MediaAction> list2 = this.rule0CustomActions;
            if (list2 != null) {
                list2.set(numValueOf.intValue(), mediaAction);
            }
            return this;
        }
        LogUtil.e$default("Media", TAG, "updateHeartAction failed,index = " + numValueOf + ", rule0CustomActions=" + this.rule0CustomActions, null, 8);
        return this;
    }
}
