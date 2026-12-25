package com.heytap.accessory.file.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FileDescription {
    public long a;
    public String b;
    public String c;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public long a;
        public String b;
        public String c;

        public Builder setCustomFileInfo(String str) {
            this.c = str;
            return this;
        }

        public Builder setFileName(String str) {
            this.b = str;
            return this;
        }

        public Builder setFileSize(long j) {
            this.a = j;
            return this;
        }
    }

    public String getCustomFileInfo() {
        return this.c;
    }

    public String getFileName() {
        return this.b;
    }

    public long getFileSize() {
        return this.a;
    }

    public void setCustomFileInfo(String str) {
        this.c = str;
    }

    public void setFileName(String str) {
        this.b = str;
    }

    public void setFileSize(long j) {
        this.a = j;
    }
}
