package com.android.systemui.inputdevice.tutorial.data.repository;

import androidx.datastore.preferences.core.PreferencesFactory;
import com.android.systemui.inputdevice.tutorial.data.repository.TutorialSchedulerRepository;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class TutorialSchedulerRepository$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TutorialSchedulerRepository.Companion companion = TutorialSchedulerRepository.Companion;
        return PreferencesFactory.createEmpty();
    }
}
