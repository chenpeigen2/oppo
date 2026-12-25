package com.android.compose.animation.scene;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class UserActionResult {
    public static final Companion Companion = new Companion();
    public final boolean requiresFullDistanceSwipe;
    private final TransitionKey transitionKey;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ChangeScene extends UserActionResult {
        public final boolean requiresFullDistanceSwipe;
        private final SceneKey toScene;
        private final TransitionKey transitionKey;

        public ChangeScene(SceneKey sceneKey, TransitionKey transitionKey, boolean z) {
            super(transitionKey, z);
            this.toScene = sceneKey;
            this.transitionKey = transitionKey;
            this.requiresFullDistanceSwipe = z;
        }

        public final SceneKey component1() {
            return this.toScene;
        }

        public final TransitionKey component2() {
            return this.transitionKey;
        }

        public final ChangeScene copy$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(SceneKey sceneKey, TransitionKey transitionKey, boolean z) {
            return new ChangeScene(sceneKey, transitionKey, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ChangeScene)) {
                return false;
            }
            ChangeScene changeScene = (ChangeScene) obj;
            return Intrinsics.areEqual(this.toScene, changeScene.toScene) && Intrinsics.areEqual(this.transitionKey, changeScene.transitionKey) && this.requiresFullDistanceSwipe == changeScene.requiresFullDistanceSwipe;
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public boolean getRequiresFullDistanceSwipe() {
            return this.requiresFullDistanceSwipe;
        }

        public final SceneKey getToScene() {
            return this.toScene;
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public TransitionKey getTransitionKey() {
            return this.transitionKey;
        }

        public final int hashCode() {
            int iHashCode = this.toScene.hashCode() * 31;
            TransitionKey transitionKey = this.transitionKey;
            return Boolean.hashCode(this.requiresFullDistanceSwipe) + ((iHashCode + (transitionKey == null ? 0 : transitionKey.hashCode())) * 31);
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public ContentKey toContent$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(SceneKey sceneKey) {
            return this.toScene;
        }

        public String toString() {
            SceneKey sceneKey = this.toScene;
            TransitionKey transitionKey = this.transitionKey;
            StringBuilder sb = new StringBuilder("ChangeScene(toScene=");
            sb.append(sceneKey);
            sb.append(", transitionKey=");
            sb.append(transitionKey);
            sb.append(", requiresFullDistanceSwipe=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.requiresFullDistanceSwipe);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ UserActionResult invoke$default(Companion companion, SceneKey sceneKey, TransitionKey transitionKey, int i) {
            if ((i & 2) != 0) {
                transitionKey = null;
            }
            return companion.invoke(sceneKey, transitionKey, false);
        }

        public final UserActionResult invoke(SceneKey sceneKey, TransitionKey transitionKey, boolean z) {
            return new ChangeScene(sceneKey, transitionKey, z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReplaceByOverlay extends UserActionResult {
        private final OverlayKey overlay;
        public final boolean requiresFullDistanceSwipe;
        private final TransitionKey transitionKey;

        public ReplaceByOverlay(OverlayKey overlayKey, TransitionKey transitionKey, boolean z) {
            super(transitionKey, z);
            this.overlay = overlayKey;
            this.transitionKey = transitionKey;
            this.requiresFullDistanceSwipe = z;
        }

        public final OverlayKey component1() {
            return this.overlay;
        }

        public final TransitionKey component2() {
            return this.transitionKey;
        }

        public final ReplaceByOverlay copy(OverlayKey overlayKey, TransitionKey transitionKey, boolean z) {
            return new ReplaceByOverlay(overlayKey, transitionKey, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ReplaceByOverlay)) {
                return false;
            }
            ReplaceByOverlay replaceByOverlay = (ReplaceByOverlay) obj;
            return Intrinsics.areEqual(this.overlay, replaceByOverlay.overlay) && Intrinsics.areEqual(this.transitionKey, replaceByOverlay.transitionKey) && this.requiresFullDistanceSwipe == replaceByOverlay.requiresFullDistanceSwipe;
        }

        public final OverlayKey getOverlay() {
            return this.overlay;
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public boolean getRequiresFullDistanceSwipe() {
            return this.requiresFullDistanceSwipe;
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public TransitionKey getTransitionKey() {
            return this.transitionKey;
        }

        public final int hashCode() {
            int iHashCode = this.overlay.hashCode() * 31;
            TransitionKey transitionKey = this.transitionKey;
            return Boolean.hashCode(this.requiresFullDistanceSwipe) + ((iHashCode + (transitionKey == null ? 0 : transitionKey.hashCode())) * 31);
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public ContentKey toContent$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(SceneKey sceneKey) {
            return this.overlay;
        }

        public String toString() {
            OverlayKey overlayKey = this.overlay;
            TransitionKey transitionKey = this.transitionKey;
            StringBuilder sb = new StringBuilder("ReplaceByOverlay(overlay=");
            sb.append(overlayKey);
            sb.append(", transitionKey=");
            sb.append(transitionKey);
            sb.append(", requiresFullDistanceSwipe=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.requiresFullDistanceSwipe);
        }
    }

    public UserActionResult(TransitionKey transitionKey, boolean z) {
        this.transitionKey = transitionKey;
        this.requiresFullDistanceSwipe = z;
    }

    public boolean getRequiresFullDistanceSwipe() {
        return this.requiresFullDistanceSwipe;
    }

    public TransitionKey getTransitionKey() {
        return this.transitionKey;
    }

    public abstract ContentKey toContent$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(SceneKey sceneKey);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShowOverlay extends UserActionResult {
        private final HideCurrentOverlays hideCurrentOverlays;
        private final OverlayKey overlay;
        public final boolean requiresFullDistanceSwipe;
        private final TransitionKey transitionKey;

        public /* synthetic */ ShowOverlay(OverlayKey overlayKey, HideCurrentOverlays.Some some, int i) {
            this(overlayKey, null, false, (i & 8) != 0 ? HideCurrentOverlays.None.INSTANCE : some);
        }

        public final OverlayKey component1() {
            return this.overlay;
        }

        public final TransitionKey component2() {
            return this.transitionKey;
        }

        public final HideCurrentOverlays component4() {
            return this.hideCurrentOverlays;
        }

        public final ShowOverlay copy(OverlayKey overlayKey, TransitionKey transitionKey, boolean z, HideCurrentOverlays hideCurrentOverlays) {
            return new ShowOverlay(overlayKey, transitionKey, z, hideCurrentOverlays);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShowOverlay)) {
                return false;
            }
            ShowOverlay showOverlay = (ShowOverlay) obj;
            return Intrinsics.areEqual(this.overlay, showOverlay.overlay) && Intrinsics.areEqual(this.transitionKey, showOverlay.transitionKey) && this.requiresFullDistanceSwipe == showOverlay.requiresFullDistanceSwipe && Intrinsics.areEqual(this.hideCurrentOverlays, showOverlay.hideCurrentOverlays);
        }

        public final HideCurrentOverlays getHideCurrentOverlays() {
            return this.hideCurrentOverlays;
        }

        public final OverlayKey getOverlay() {
            return this.overlay;
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public boolean getRequiresFullDistanceSwipe() {
            return this.requiresFullDistanceSwipe;
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public TransitionKey getTransitionKey() {
            return this.transitionKey;
        }

        public final int hashCode() {
            int iHashCode = this.overlay.hashCode() * 31;
            TransitionKey transitionKey = this.transitionKey;
            return this.hideCurrentOverlays.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (transitionKey == null ? 0 : transitionKey.hashCode())) * 31, 31, this.requiresFullDistanceSwipe);
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public ContentKey toContent$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(SceneKey sceneKey) {
            return this.overlay;
        }

        public String toString() {
            return "ShowOverlay(overlay=" + this.overlay + ", transitionKey=" + this.transitionKey + ", requiresFullDistanceSwipe=" + this.requiresFullDistanceSwipe + ", hideCurrentOverlays=" + this.hideCurrentOverlays + ")";
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class HideCurrentOverlays {

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class All extends HideCurrentOverlays {
                public static final All INSTANCE = new All();
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class None extends HideCurrentOverlays {
                public static final None INSTANCE = new None();
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Some extends HideCurrentOverlays {
                private final Set<OverlayKey> overlays;

                public Some(OverlayKey... overlayKeyArr) {
                    this((Set<OverlayKey>) ArraysKt___ArraysKt.toSet(overlayKeyArr));
                }

                public final Set<OverlayKey> getOverlays() {
                    return this.overlays;
                }

                public Some(Set<OverlayKey> set) {
                    this.overlays = set;
                }
            }
        }

        public ShowOverlay(OverlayKey overlayKey, TransitionKey transitionKey, boolean z, HideCurrentOverlays hideCurrentOverlays) {
            super(transitionKey, z);
            this.overlay = overlayKey;
            this.transitionKey = transitionKey;
            this.requiresFullDistanceSwipe = z;
            this.hideCurrentOverlays = hideCurrentOverlays;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HideOverlay extends UserActionResult {
        private final OverlayKey overlay;
        public final boolean requiresFullDistanceSwipe;
        private final TransitionKey transitionKey;

        public HideOverlay(OverlayKey overlayKey, TransitionKey transitionKey, boolean z) {
            super(transitionKey, z);
            this.overlay = overlayKey;
            this.transitionKey = transitionKey;
            this.requiresFullDistanceSwipe = z;
        }

        public final OverlayKey component1() {
            return this.overlay;
        }

        public final TransitionKey component2() {
            return this.transitionKey;
        }

        public final HideOverlay copy(OverlayKey overlayKey, TransitionKey transitionKey, boolean z) {
            return new HideOverlay(overlayKey, transitionKey, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HideOverlay)) {
                return false;
            }
            HideOverlay hideOverlay = (HideOverlay) obj;
            return Intrinsics.areEqual(this.overlay, hideOverlay.overlay) && Intrinsics.areEqual(this.transitionKey, hideOverlay.transitionKey) && this.requiresFullDistanceSwipe == hideOverlay.requiresFullDistanceSwipe;
        }

        public final OverlayKey getOverlay() {
            return this.overlay;
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public boolean getRequiresFullDistanceSwipe() {
            return this.requiresFullDistanceSwipe;
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public TransitionKey getTransitionKey() {
            return this.transitionKey;
        }

        public final int hashCode() {
            int iHashCode = this.overlay.hashCode() * 31;
            TransitionKey transitionKey = this.transitionKey;
            return Boolean.hashCode(this.requiresFullDistanceSwipe) + ((iHashCode + (transitionKey == null ? 0 : transitionKey.hashCode())) * 31);
        }

        @Override // com.android.compose.animation.scene.UserActionResult
        public ContentKey toContent$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(SceneKey sceneKey) {
            return sceneKey;
        }

        public String toString() {
            OverlayKey overlayKey = this.overlay;
            TransitionKey transitionKey = this.transitionKey;
            StringBuilder sb = new StringBuilder("HideOverlay(overlay=");
            sb.append(overlayKey);
            sb.append(", transitionKey=");
            sb.append(transitionKey);
            sb.append(", requiresFullDistanceSwipe=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.requiresFullDistanceSwipe);
        }

        public /* synthetic */ HideOverlay(OverlayKey overlayKey) {
            this(overlayKey, null, false);
        }
    }
}
