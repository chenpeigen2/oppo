package com.android.systemui.keyguard.shared.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DozeTransitionModel {
    private final DozeStateModel from;
    private final DozeStateModel to;

    public DozeTransitionModel(DozeStateModel dozeStateModel, DozeStateModel dozeStateModel2) {
        this.from = dozeStateModel;
        this.to = dozeStateModel2;
    }

    public final DozeStateModel component1() {
        return this.from;
    }

    public final DozeStateModel component2() {
        return this.to;
    }

    public final DozeTransitionModel copy(DozeStateModel dozeStateModel, DozeStateModel dozeStateModel2) {
        return new DozeTransitionModel(dozeStateModel, dozeStateModel2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DozeTransitionModel)) {
            return false;
        }
        DozeTransitionModel dozeTransitionModel = (DozeTransitionModel) obj;
        return this.from == dozeTransitionModel.from && this.to == dozeTransitionModel.to;
    }

    public final DozeStateModel getFrom() {
        return this.from;
    }

    public final DozeStateModel getTo() {
        return this.to;
    }

    public final int hashCode() {
        return this.to.hashCode() + (this.from.hashCode() * 31);
    }

    public String toString() {
        return "DozeTransitionModel(from=" + this.from + ", to=" + this.to + ")";
    }
}
