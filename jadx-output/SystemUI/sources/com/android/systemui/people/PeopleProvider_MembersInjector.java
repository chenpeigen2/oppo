package com.android.systemui.people;

import dagger.Lazy;
import dagger.MembersInjector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class PeopleProvider_MembersInjector implements MembersInjector {
    public static void injectMPeopleSpaceWidgetManager(PeopleProvider peopleProvider, Lazy lazy) {
        peopleProvider.mPeopleSpaceWidgetManager = lazy;
    }
}
