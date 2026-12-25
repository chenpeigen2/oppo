package com.android.settingslib.messageentry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MessageEntry {
    public int displayOrder;
    public String entrancePath;
    public String module;
    public String moduleResName;
    public String msgId;
    public String pkgName;
    public String targetAction;
    public String targetPackageName;
    public String title;
    public String titleResName;

    public int getDisplayOrder() {
        return this.displayOrder;
    }

    public String getEntrancePath() {
        return this.entrancePath;
    }

    public String getModule() {
        return this.module;
    }

    public String getModuleResName() {
        return this.moduleResName;
    }

    public String getMsgId() {
        return this.msgId;
    }

    public String getPkgName() {
        return this.pkgName;
    }

    public int getRecommend() {
        return 0;
    }

    public String getTargetAction() {
        return this.targetAction;
    }

    public String getTargetPackageName() {
        return this.targetPackageName;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTitleResName() {
        return this.titleResName;
    }
}
