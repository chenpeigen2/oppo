package com.android.systemui.personalcontext.dagger;

import android.content.Context;
import android.service.personalcontext.PersonalContextManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PersonalContextModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final PersonalContextManager providePersonalContextManager(Context context) {
            return (PersonalContextManager) context.getSystemService(PersonalContextManager.class);
        }
    }
}
