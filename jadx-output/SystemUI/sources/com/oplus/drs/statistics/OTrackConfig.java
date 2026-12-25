package com.oplus.drs.statistics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OTrackConfig {
    public static final OTrackConfig DUMMY;
    public static final int ENV_DEBUG = 1;
    public static final int ENV_RELEASE = 0;
    public static final int HEADER_FLAG_GUID = 4;
    public static final int HEADER_FLAG_IMEI = 1;
    public static final int HEADER_FLAG_PCBA = 2;
    public String mAppName;
    public int mEnv;
    public int mHeaderFlag;
    public int mIpcIdleUnbindMinutes;
    public String mPackageName;
    public String mVersionName;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Builder {
        public String appName;
        public int headerFlag;
        public String packageName;
        public String versionName;
        public int env = 0;
        public int ipcIdleUnbindMinutes = 10;

        public OTrackConfig build() {
            OTrackConfig oTrackConfig = new OTrackConfig();
            oTrackConfig.mEnv = this.env;
            oTrackConfig.mPackageName = this.packageName;
            oTrackConfig.mVersionName = this.versionName;
            oTrackConfig.mAppName = this.appName;
            oTrackConfig.mHeaderFlag = this.headerFlag;
            oTrackConfig.mIpcIdleUnbindMinutes = this.ipcIdleUnbindMinutes;
            return oTrackConfig;
        }

        public Builder enableGuidHeader() {
            this.headerFlag |= 4;
            return this;
        }

        public Builder enableImeiHeader() {
            this.headerFlag |= 1;
            return this;
        }

        public Builder enablePcbaHeader() {
            this.headerFlag |= 2;
            return this;
        }

        public Builder setAppName(String str) {
            this.appName = str;
            return this;
        }

        public Builder setEnv(int i) {
            this.env = i;
            return this;
        }

        public Builder setIpcIdleUnbindMinutes(int i) {
            if (i < 1) {
                i = 1;
            }
            this.ipcIdleUnbindMinutes = i;
            return this;
        }

        public Builder setPackageName(String str) {
            this.packageName = str;
            return this;
        }

        public Builder setVersionName(String str) {
            this.versionName = str;
            return this;
        }
    }

    static {
        OTrackConfig oTrackConfig = new OTrackConfig();
        oTrackConfig.mPackageName = "";
        oTrackConfig.mVersionName = "";
        oTrackConfig.mAppName = "";
        oTrackConfig.mIpcIdleUnbindMinutes = 10;
        DUMMY = oTrackConfig;
    }

    public String getAppName() {
        return this.mAppName;
    }

    public int getEnv() {
        return this.mEnv;
    }

    public int getHeaderFlag() {
        return this.mHeaderFlag;
    }

    public int getIpcIdleUnbindMinutes() {
        return this.mIpcIdleUnbindMinutes;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public String getVersionName() {
        return this.mVersionName;
    }

    public void setAppName(String str) {
        this.mAppName = str;
    }

    public void setPackageName(String str) {
        this.mPackageName = str;
    }

    public void setVersionName(String str) {
        this.mVersionName = str;
    }
}
