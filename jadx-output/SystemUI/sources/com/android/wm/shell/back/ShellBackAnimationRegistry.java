package com.android.wm.shell.back;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.res.Configuration;
import android.util.Log;
import android.util.SparseArray;
import android.window.BackNavigationInfo;
import com.android.wm.shell.back.ShellBackAnimation;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ShellBackAnimationRegistry {
    private static final String TAG = "ShellBackPreview";
    private final SparseArray<BackAnimationRunner> mAnimationDefinition;
    private final ShellBackAnimation mCrossTaskAnimation;
    private final ShellBackAnimation mCustomizeActivityAnimation;
    private ShellBackAnimation mDefaultCrossActivityAnimation;
    private final ArrayList<Integer> mSupportedAnimators;
    private boolean mSupportedAnimatorsChanged;

    public ShellBackAnimationRegistry(@Nullable @ShellBackAnimation.CrossActivity ShellBackAnimation shellBackAnimation, @ShellBackAnimation.CrossTask @Nullable ShellBackAnimation shellBackAnimation2, @ShellBackAnimation.DialogClose @Nullable ShellBackAnimation shellBackAnimation3, @ShellBackAnimation.CustomizeActivity @Nullable ShellBackAnimation shellBackAnimation4, @ShellBackAnimation.ReturnToHome @Nullable ShellBackAnimation shellBackAnimation5) {
        SparseArray<BackAnimationRunner> sparseArray = new SparseArray<>();
        this.mAnimationDefinition = sparseArray;
        this.mSupportedAnimatorsChanged = false;
        this.mSupportedAnimators = new ArrayList<>();
        if (shellBackAnimation != null) {
            sparseArray.set(2, shellBackAnimation.getRunner());
        }
        if (shellBackAnimation2 != null) {
            sparseArray.set(3, shellBackAnimation2.getRunner());
        }
        if (shellBackAnimation3 != null) {
            sparseArray.set(0, shellBackAnimation3.getRunner());
        }
        if (shellBackAnimation5 != null) {
            sparseArray.set(1, shellBackAnimation5.getRunner());
        }
        this.mDefaultCrossActivityAnimation = shellBackAnimation;
        this.mCustomizeActivityAnimation = shellBackAnimation4;
        this.mCrossTaskAnimation = shellBackAnimation2;
        updateSupportedAnimators();
    }

    private void updateSupportedAnimators() {
        this.mSupportedAnimators.clear();
        for (int size = this.mAnimationDefinition.size() - 1; size >= 0; size--) {
            this.mSupportedAnimators.add(Integer.valueOf(this.mAnimationDefinition.keyAt(size)));
        }
        this.mSupportedAnimatorsChanged = true;
    }

    public boolean cancel(int i) {
        BackAnimationRunner backAnimationRunner = this.mAnimationDefinition.get(i);
        if (backAnimationRunner == null) {
            return false;
        }
        backAnimationRunner.cancelAnimation();
        return true;
    }

    public BackAnimationRunner getAnimationRunnerAndInit(BackNavigationInfo backNavigationInfo) {
        int type = backNavigationInfo.getType();
        if (type == 2 && this.mAnimationDefinition.contains(type)) {
            ShellBackAnimation shellBackAnimation = this.mCustomizeActivityAnimation;
            if (shellBackAnimation == null || !shellBackAnimation.prepareNextAnimation(backNavigationInfo.getCustomAnimationInfo(), 0)) {
                ShellBackAnimation shellBackAnimation2 = this.mDefaultCrossActivityAnimation;
                if (shellBackAnimation2 != null) {
                    shellBackAnimation2.prepareNextAnimation(null, backNavigationInfo.getLetterboxColor());
                }
            } else {
                this.mAnimationDefinition.get(type).resetWaitingAnimation();
                this.mAnimationDefinition.set(2, this.mCustomizeActivityAnimation.getRunner());
            }
        }
        BackAnimationRunner backAnimationRunner = this.mAnimationDefinition.get(type);
        if (backAnimationRunner == null) {
            Log.e(TAG, "Animation didn't be defined for type " + BackNavigationInfo.typeToString(type));
        }
        return backAnimationRunner;
    }

    public ArrayList<Integer> getSupportedAnimators() {
        this.mSupportedAnimatorsChanged = false;
        return this.mSupportedAnimators;
    }

    public boolean hasSupportedAnimatorsChanged() {
        return this.mSupportedAnimatorsChanged;
    }

    public boolean isAnimationCancelledOrNull(int i) {
        BackAnimationRunner backAnimationRunner = this.mAnimationDefinition.get(i);
        if (backAnimationRunner == null) {
            return true;
        }
        return backAnimationRunner.isAnimationCancelled();
    }

    public boolean isWaitingAnimation(int i) {
        BackAnimationRunner backAnimationRunner = this.mAnimationDefinition.get(i);
        if (backAnimationRunner == null) {
            return false;
        }
        return backAnimationRunner.isWaitingAnimation();
    }

    public void onConfigurationChanged(Configuration configuration) {
        ShellBackAnimation shellBackAnimation = this.mCustomizeActivityAnimation;
        if (shellBackAnimation != null) {
            shellBackAnimation.onConfigurationChanged(configuration);
        }
        ShellBackAnimation shellBackAnimation2 = this.mDefaultCrossActivityAnimation;
        if (shellBackAnimation2 != null) {
            shellBackAnimation2.onConfigurationChanged(configuration);
        }
        ShellBackAnimation shellBackAnimation3 = this.mCrossTaskAnimation;
        if (shellBackAnimation3 != null) {
            shellBackAnimation3.onConfigurationChanged(configuration);
        }
    }

    public void registerAnimation(int i, @NonNull BackAnimationRunner backAnimationRunner) {
        this.mAnimationDefinition.set(i, backAnimationRunner);
        if (2 == i) {
            this.mDefaultCrossActivityAnimation = null;
        }
        updateSupportedAnimators();
    }

    public void resetDefaultCrossActivity() {
        if (this.mDefaultCrossActivityAnimation == null || !this.mAnimationDefinition.contains(2)) {
            return;
        }
        this.mAnimationDefinition.set(2, this.mDefaultCrossActivityAnimation.getRunner());
    }

    public boolean startGesture(int i) {
        BackAnimationRunner backAnimationRunner = this.mAnimationDefinition.get(i);
        if (backAnimationRunner == null) {
            return false;
        }
        backAnimationRunner.startGesture();
        return true;
    }

    public void unregisterAnimation(int i) {
        this.mAnimationDefinition.remove(i);
        if (2 == i) {
            this.mDefaultCrossActivityAnimation = null;
        }
        updateSupportedAnimators();
    }
}
