package com.android.systemui.dreams.domain.interactor;

import android.content.ComponentName;
import android.os.UserHandle;
import com.android.systemui.dreams.data.repository.DreamRepository;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamInteractor {
    private final Flow dreamState;
    private final DreamRepository repository;

    public DreamInteractor(DreamRepository dreamRepository) {
        this.repository = dreamRepository;
        this.dreamState = dreamRepository.getDreamState();
    }

    public final Flow getDreamState() {
        return this.dreamState;
    }

    public final Object setActiveDream(ComponentName componentName, UserHandle userHandle, Continuation continuation) {
        return this.repository.setActiveDream(componentName, userHandle, continuation);
    }
}
