package com.facebook.rebound;

import android.os.SystemClock;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.facebook.rebound.AndroidSpringLooperFactory$ChoreographerAndroidSpringLooper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class BaseSpringSystem {
    public Set mActiveSprings;
    public boolean mIdle;
    public CopyOnWriteArraySet mListeners;
    public AndroidSpringLooperFactory$ChoreographerAndroidSpringLooper mSpringLooper;
    public Map mSpringRegistry;

    public final void activateSpring(String str) {
        Spring spring = (Spring) this.mSpringRegistry.get(str);
        if (spring == null) {
            Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("springId ", str, " does not reference a registered spring"));
            return;
        }
        this.mActiveSprings.add(spring);
        if (getIsIdle()) {
            this.mIdle = false;
            AndroidSpringLooperFactory$ChoreographerAndroidSpringLooper androidSpringLooperFactory$ChoreographerAndroidSpringLooper = this.mSpringLooper;
            boolean z = androidSpringLooperFactory$ChoreographerAndroidSpringLooper.mStarted;
            AndroidSpringLooperFactory$ChoreographerAndroidSpringLooper.AnonymousClass1 anonymousClass1 = androidSpringLooperFactory$ChoreographerAndroidSpringLooper.mFrameCallback;
            if (z) {
                return;
            }
            androidSpringLooperFactory$ChoreographerAndroidSpringLooper.mStarted = true;
            androidSpringLooperFactory$ChoreographerAndroidSpringLooper.mLastTime = SystemClock.uptimeMillis();
            androidSpringLooperFactory$ChoreographerAndroidSpringLooper.mChoreographer.removeFrameCallback(anonymousClass1);
            androidSpringLooperFactory$ChoreographerAndroidSpringLooper.mChoreographer.postFrameCallback(anonymousClass1);
        }
    }

    public List<Spring> getAllSprings() {
        Collection collectionValues = this.mSpringRegistry.values();
        return Collections.unmodifiableList(collectionValues instanceof List ? (List) collectionValues : new ArrayList(collectionValues));
    }

    public boolean getIsIdle() {
        return this.mIdle;
    }

    public final void registerSpring(Spring spring) {
        if (this.mSpringRegistry.containsKey(spring.getId())) {
            Path$$ExternalSyntheticBUOutline0.m("spring is already registered");
        } else {
            this.mSpringRegistry.put(spring.getId(), spring);
        }
    }
}
