package com.android.systemui.statusbar.pipeline.shared.ui.model;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface InternetTileIconModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ResourceId implements InternetTileIconModel {
        public final int resId;

        public ResourceId(int i) {
            this.resId = i;
        }

        public final ResourceId copy(int i) {
            return new ResourceId(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ResourceId) && this.resId == ((ResourceId) obj).resId;
        }

        public final int getResId() {
            return this.resId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.resId);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.resId, "ResourceId(resId=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Satellite implements InternetTileIconModel {
        private final Icon.Resource resourceIcon;

        public Satellite(Icon.Resource resource) {
            this.resourceIcon = resource;
        }

        public final Icon.Resource component1() {
            return this.resourceIcon;
        }

        public final Satellite copy(Icon.Resource resource) {
            return new Satellite(resource);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Satellite) && Intrinsics.areEqual(this.resourceIcon, ((Satellite) obj).resourceIcon);
        }

        public final Icon.Resource getResourceIcon() {
            return this.resourceIcon;
        }

        public final int hashCode() {
            return this.resourceIcon.hashCode();
        }

        public String toString() {
            return "Satellite(resourceIcon=" + this.resourceIcon + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SignalLevel implements InternetTileIconModel {
        public final int level;

        public SignalLevel(int i) {
            this.level = i;
        }

        public final SignalLevel copy(int i) {
            return new SignalLevel(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SignalLevel) && this.level == ((SignalLevel) obj).level;
        }

        public final int getLevel() {
            return this.level;
        }

        public final int hashCode() {
            return Integer.hashCode(this.level);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.level, "SignalLevel(level=", ")");
        }
    }
}
