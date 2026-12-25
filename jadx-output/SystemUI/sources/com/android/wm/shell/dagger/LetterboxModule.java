package com.android.wm.shell.dagger;

import android.annotation.NonNull;
import com.android.wm.shell.compatui.letterbox.DelegateLetterboxTransitionObserver;
import com.android.wm.shell.compatui.letterbox.LetterboxControllerStrategy;
import com.android.wm.shell.compatui.letterbox.MixedLetterboxController;
import com.android.wm.shell.compatui.letterbox.config.LetterboxDependenciesHelper;
import com.android.wm.shell.compatui.letterbox.lifecycle.ActivityLetterboxLifecycleEventFactory;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleController;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleControllerImpl;
import com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleEventFactory;
import com.android.wm.shell.compatui.letterbox.lifecycle.MultiLetterboxLifecycleEventFactory;
import com.android.wm.shell.compatui.letterbox.lifecycle.SkipLetterboxLifecycleEventFactory;
import com.android.wm.shell.compatui.letterbox.lifecycle.TaskIdResolver;
import com.android.wm.shell.compatui.letterbox.lifecycle.TaskInfoLetterboxLifecycleEventFactory;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoRepository;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class LetterboxModule {
    @WMSingleton
    public static DelegateLetterboxTransitionObserver provideDelegateLetterboxTransitionObserver(@NonNull ShellInit shellInit, @NonNull Transitions transitions, @NonNull LetterboxLifecycleController letterboxLifecycleController, @NonNull LetterboxLifecycleEventFactory letterboxLifecycleEventFactory) {
        return new DelegateLetterboxTransitionObserver(shellInit, transitions, letterboxLifecycleController, letterboxLifecycleEventFactory);
    }

    @WMSingleton
    public static LetterboxLifecycleController provideLetterboxLifecycleController(@NonNull MixedLetterboxController mixedLetterboxController, @NonNull LetterboxControllerStrategy letterboxControllerStrategy) {
        return new LetterboxLifecycleControllerImpl(mixedLetterboxController, letterboxControllerStrategy);
    }

    @WMSingleton
    public static LetterboxLifecycleEventFactory provideLetterboxLifecycleEventFactory(@NonNull SkipLetterboxLifecycleEventFactory skipLetterboxLifecycleEventFactory, @NonNull LetterboxTaskInfoRepository letterboxTaskInfoRepository, @NonNull LetterboxDependenciesHelper letterboxDependenciesHelper, @NonNull TaskIdResolver taskIdResolver) {
        return new MultiLetterboxLifecycleEventFactory(List.of(skipLetterboxLifecycleEventFactory, new ActivityLetterboxLifecycleEventFactory(letterboxTaskInfoRepository, letterboxDependenciesHelper), new TaskInfoLetterboxLifecycleEventFactory(letterboxDependenciesHelper, letterboxTaskInfoRepository, taskIdResolver)));
    }
}
