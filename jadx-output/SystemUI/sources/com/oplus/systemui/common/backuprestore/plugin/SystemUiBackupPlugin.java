package com.oplus.systemui.common.backuprestore.plugin;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.content.Context;
import android.os.Bundle;
import android.util.Xml;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.oplus.backup.sdk.common.host.BREngineConfig;
import com.oplus.backup.sdk.component.BRPluginHandler;
import com.oplus.backup.sdk.component.plugin.BackupPlugin;
import com.oplus.systemui.common.backuprestore.proxy.BackupRestoreProxyManager;
import com.oplusos.systemui.common.util.CommonLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SystemUiBackupPlugin extends BackupPlugin {
    private static final String TAG = "SystemUiBackupPlugin";
    private static final int TYPE_FILE_INFO = 8111;
    private int mBackupDataSize;
    private int mCompletedCount;
    private Context mContext;
    private boolean mIsCancel;
    private boolean mIsPause;
    private SystemUiXmlComposer mSystemUiXmlComposer;
    private int mMaxCount = -1;
    private Object mPauseLock = new Object();
    private HashMap<String, String> mBackupDatas = new HashMap<>();

    private void initData() {
        if (this.mMaxCount < 0) {
            this.mBackupDatas.clear();
            this.mBackupDatas.putAll(BackupRestoreProxyManager.Companion.getInstance().handleBackup(this.mContext));
            int size = this.mBackupDatas.size();
            this.mBackupDataSize = size;
            this.mMaxCount = size;
        }
    }

    private void writeToFile(String str, byte[] bArr) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(getFileDescriptor(str));
            try {
                fileOutputStream.write(bArr, 0, bArr.length);
                fileOutputStream.flush();
                fileOutputStream.close();
            } finally {
            }
        } catch (IOException e) {
            CommonLog.Companion.error(TAG, "writeToFile", e);
        }
    }

    public void onBackup(Bundle bundle) throws IllegalStateException, IOException, IllegalArgumentException {
        if (this.mMaxCount <= 0 || this.mSystemUiXmlComposer == null) {
            return;
        }
        while (!this.mIsCancel && this.mCompletedCount < this.mMaxCount) {
            synchronized (this.mPauseLock) {
                while (this.mIsPause) {
                    try {
                        this.mPauseLock.wait();
                    } catch (InterruptedException e) {
                        CommonLog.Companion.error(TAG, "onBackup", e);
                    }
                }
            }
            for (Map.Entry<String, String> entry : this.mBackupDatas.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                SystemUiXmlComposer systemUiXmlComposer = this.mSystemUiXmlComposer;
                systemUiXmlComposer.getClass();
                try {
                    systemUiXmlComposer.mSerializer.startTag("", "CONTROL_CENTER_TAG");
                    systemUiXmlComposer.mSerializer.attribute("", key, value);
                    systemUiXmlComposer.mSerializer.endTag("", "CONTROL_CENTER_TAG");
                } catch (IOException | IllegalArgumentException | IllegalStateException e2) {
                    CommonLog.Companion.error("SystemUiXmlComposer", "addRecord", e2);
                }
                this.mCompletedCount++;
                Bundle bundle2 = new Bundle();
                bundle2.putInt("max_count", this.mMaxCount);
                bundle2.putInt("completed_count", this.mCompletedCount);
                getPluginHandler().updateProgress(bundle2);
            }
        }
        SystemUiXmlComposer systemUiXmlComposer2 = this.mSystemUiXmlComposer;
        systemUiXmlComposer2.getClass();
        try {
            systemUiXmlComposer2.mSerializer.endTag("", "SYSTEMUI_RECORD");
            systemUiXmlComposer2.mSerializer.endDocument();
        } catch (IOException | IllegalArgumentException | IllegalStateException e3) {
            CommonLog.Companion.error("SystemUiXmlComposer", "endCompose", e3);
        }
        String xmlInfo = this.mSystemUiXmlComposer.getXmlInfo();
        if (this.mCompletedCount <= 0 || xmlInfo == null) {
            return;
        }
        BREngineConfig bREngineConfig = getBREngineConfig();
        StringBuilder sb = new StringBuilder();
        sb.append(bREngineConfig.getBackupRootPath());
        String str = File.separator;
        sb.append(str);
        writeToFile(Fragment$5$$ExternalSyntheticOutline0.m(SystemUiXmlComposer.FOLDER, str, "Systemui.xml", sb), xmlInfo.getBytes(StandardCharsets.UTF_8));
    }

    public void onCancel(Bundle bundle) {
        this.mIsCancel = true;
        this.mIsPause = false;
        synchronized (this.mPauseLock) {
            this.mPauseLock.notifyAll();
        }
    }

    public void onContinue(Bundle bundle) {
        this.mIsPause = false;
        synchronized (this.mPauseLock) {
            this.mPauseLock.notifyAll();
        }
    }

    @Override // com.oplus.backup.sdk.component.plugin.AbstractPlugin
    public void onCreate(Context context, BRPluginHandler bRPluginHandler, BREngineConfig bREngineConfig) {
        super.onCreate(context, bRPluginHandler, bREngineConfig);
        this.mContext = context;
    }

    public Bundle onDestroy(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt("br_result", this.mIsCancel ? 3 : 1);
        bundle2.putInt("max_count", this.mMaxCount);
        bundle2.putInt("completed_count", this.mCompletedCount);
        return bundle2;
    }

    public void onPause(Bundle bundle) {
        this.mIsPause = true;
    }

    public Bundle onPrepare(Bundle bundle) throws IllegalStateException, IOException, IllegalArgumentException {
        initData();
        if (this.mMaxCount > 0) {
            SystemUiXmlComposer systemUiXmlComposer = new SystemUiXmlComposer();
            this.mSystemUiXmlComposer = systemUiXmlComposer;
            systemUiXmlComposer.mSerializer = Xml.newSerializer();
            StringWriter stringWriter = new StringWriter();
            systemUiXmlComposer.mStringWriter = stringWriter;
            try {
                systemUiXmlComposer.mSerializer.setOutput(stringWriter);
                systemUiXmlComposer.mSerializer.startDocument(null, Boolean.FALSE);
                systemUiXmlComposer.mSerializer.startTag("", "SYSTEMUI_RECORD");
            } catch (IOException | IllegalArgumentException | IllegalStateException e) {
                CommonLog.Companion.error("SystemUiXmlComposer", "startCompose", e);
            }
            BREngineConfig bREngineConfig = getBREngineConfig();
            StringBuilder sb = new StringBuilder();
            sb.append(bREngineConfig.getBackupRootPath());
            String str = File.separator;
            sb.append(str);
            sb.append(SystemUiXmlComposer.FOLDER);
            String string = sb.toString();
            File file = new File(string);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(string, str, "Systemui.xml"));
            if (!file2.exists()) {
                try {
                    file2.createNewFile();
                } catch (IOException e2) {
                    CommonLog.Companion.error(TAG, "onPrepare", e2);
                }
            }
        }
        Bundle bundle2 = new Bundle();
        bundle2.putInt("max_count", this.mMaxCount);
        return bundle2;
    }

    public Bundle onPreview(Bundle bundle) {
        initData();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("max_count", this.mMaxCount);
        bundle2.putLong("preview_data_size", 0L);
        return bundle2;
    }
}
