package com.oplus.systemui.common.backuprestore.plugin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.collection.ArraySet;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.oplus.backup.sdk.common.host.BREngineConfig;
import com.oplus.backup.sdk.component.BRPluginHandler;
import com.oplus.backup.sdk.component.plugin.RestorePlugin;
import com.oplus.systemui.common.backuprestore.proxy.BackupRestoreProxyManager;
import com.oplusos.systemui.common.util.CommonLog;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class SystemUiRestorePlugin extends RestorePlugin {
    private static final int BYTE_COUNT = 512;
    private static final String TAG = "SystemUiRestorePlugin";
    private Context mContext;
    private boolean mIsCancel;
    private SystemUiXmlParser mSystemUiXmlParser;
    private int mMaxCount = -1;
    private int mCompletedCount = 0;

    private String getRestorePath(BREngineConfig bREngineConfig) {
        StringBuilder sb = new StringBuilder();
        sb.append(bREngineConfig.getRestoreRootPath());
        String str = File.separator;
        sb.append(str);
        return Fragment$5$$ExternalSyntheticOutline0.m(SystemUiXmlComposer.FOLDER, str, "Systemui.xml", sb);
    }

    private String getXmlInfo(String str) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(getFileDescriptor(str));
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[512];
                    while (true) {
                        int i = fileInputStream.read(bArr, 0, 512);
                        if (i == -1) {
                            String string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                            byteArrayOutputStream.close();
                            fileInputStream.close();
                            return string;
                        }
                        byteArrayOutputStream.write(bArr, 0, i);
                    }
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            CommonLog.Companion.error(TAG, "getXmlInfo", e);
            return null;
        }
    }

    public void onCancel(Bundle bundle) {
        this.mIsCancel = true;
    }

    public void onContinue(Bundle bundle) {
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
    }

    public Bundle onPrepare(Bundle bundle) throws XmlPullParserException, IOException {
        String xmlInfo = getXmlInfo(getRestorePath(getBREngineConfig()));
        if (this.mSystemUiXmlParser == null) {
            SystemUiXmlParser systemUiXmlParser = new SystemUiXmlParser();
            systemUiXmlParser.mList = new HashMap();
            this.mSystemUiXmlParser = systemUiXmlParser;
            Context context = this.mContext;
            try {
                if (!TextUtils.isEmpty(xmlInfo)) {
                    ArraySet allKeys = BackupRestoreProxyManager.Companion.getInstance().getAllKeys(context);
                    XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                    xmlPullParserNewPullParser.setInput(new StringReader(xmlInfo));
                    for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                        if (eventType == 2 && "CONTROL_CENTER_TAG".equals(xmlPullParserNewPullParser.getName())) {
                            int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                            for (int i = 0; i < attributeCount; i++) {
                                String attributeName = xmlPullParserNewPullParser.getAttributeName(i);
                                String attributeValue = xmlPullParserNewPullParser.getAttributeValue(i);
                                if (allKeys.contains(attributeName)) {
                                    systemUiXmlParser.mList.put(attributeName, attributeValue);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CommonLog.Companion.error("SystemUiXmlParser", "parse", e);
            }
            this.mMaxCount = this.mSystemUiXmlParser.getItemCount();
        }
        Bundle bundle2 = new Bundle();
        bundle2.putInt("max_count", this.mMaxCount);
        return bundle2;
    }

    public Bundle onPreview(Bundle bundle) {
        return null;
    }

    public void onRestore(Bundle bundle) {
        SystemUiXmlParser systemUiXmlParser;
        if (this.mIsCancel || (systemUiXmlParser = this.mSystemUiXmlParser) == null) {
            return;
        }
        Context context = this.mContext;
        systemUiXmlParser.getClass();
        BackupRestoreProxyManager.Companion.getInstance().handleRestore(context, systemUiXmlParser.mList);
        this.mCompletedCount = this.mMaxCount;
    }
}
