package com.oplusos.systemui.keyguard.wallpaper.pictorial;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PictorialPromptBean {
    private final List<String> formatArgs;
    public final int type;

    public PictorialPromptBean(int i, List<String> list) {
        this.type = i;
        this.formatArgs = list;
    }

    public final List<String> component2() {
        return this.formatArgs;
    }

    public final PictorialPromptBean copy(int i, List<String> list) {
        return new PictorialPromptBean(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PictorialPromptBean)) {
            return false;
        }
        PictorialPromptBean pictorialPromptBean = (PictorialPromptBean) obj;
        return this.type == pictorialPromptBean.type && Intrinsics.areEqual(this.formatArgs, pictorialPromptBean.formatArgs);
    }

    public final List<String> getFormatArgs() {
        return this.formatArgs;
    }

    public final int getType() {
        return this.type;
    }

    public final int hashCode() {
        return this.formatArgs.hashCode() + (Integer.hashCode(this.type) * 31);
    }

    public String toString() {
        return "PictorialPromptBean(type=" + this.type + ", formatArgs=" + this.formatArgs + ")";
    }
}
