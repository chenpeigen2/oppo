package com.android.systemui.notifications.intelligence.rules.shared.model;

import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PeopleModel {
    private final List<PersonModel> people;

    /* JADX WARN: Multi-variable type inference failed */
    public PeopleModel(List<? extends PersonModel> list) {
        this.people = list;
        if (list.isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m("People list cannot be empty");
            throw null;
        }
    }

    public final List<PersonModel> component1() {
        return this.people;
    }

    public final PeopleModel copy(List<? extends PersonModel> list) {
        return new PeopleModel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PeopleModel) && Intrinsics.areEqual(this.people, ((PeopleModel) obj).people);
    }

    public final List<PersonModel> getPeople() {
        return this.people;
    }

    public final int hashCode() {
        return this.people.hashCode();
    }

    public String toString() {
        return MessageTemplateData$$ExternalSyntheticOutline0.m("PeopleModel(people=", this.people, ")");
    }
}
