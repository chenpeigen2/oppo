package com.heytap.accessory.utils;

import android.content.Context;
import com.heytap.accessory.bean.ServiceProfile;
import com.heytap.accessory.logging.SdkLog;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ConfigUtil {
    public static ConfigUtil d;
    public Context a;
    public HashMap b;

    public static synchronized ConfigUtil getDefaultInstance(Context context) {
        try {
            if (d == null) {
                ConfigUtil configUtil = new ConfigUtil();
                configUtil.a = context;
                VarHandle.storeStoreFence();
                d = configUtil;
            }
        } catch (Throwable th) {
            throw th;
        }
        return d;
    }

    public final synchronized void a() {
        synchronized (ConfigUtil.class) {
            try {
                byte[][] xml = ServiceXmlReader.getInstance(this.a).readXml(this.a.getPackageName());
                if (xml == null) {
                    throw new ResourceParserException("readXml failed");
                }
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (byte[] bArr : xml) {
                    try {
                        List servicesXML = ServiceXmlReader.parseServicesXML(bArr);
                        if (servicesXML != null && !servicesXML.isEmpty()) {
                            arrayList.addAll(servicesXML);
                        }
                    } catch (ResourceParserException e) {
                        throw new ResourceParserException(e);
                    }
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ServiceProfile serviceProfile = (ServiceProfile) obj;
                    if (this.b == null) {
                        this.b = new HashMap();
                    }
                    this.b.put(serviceProfile.getServiceImpl(), serviceProfile);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.b == null) {
            throw new ResourceParserException("Unable to parse the accessory services configuration file");
        }
        SdkLog.d("ConfigUtil", "parse the accessory services size:" + this.b.size());
    }

    public final synchronized ServiceProfile fetchServicesDescription(String str) {
        if (this.b == null) {
            try {
                a();
            } catch (ResourceParserException e) {
                SdkLog.e("ConfigUtil", e);
            }
        }
        HashMap map = this.b;
        if (map != null && map.get(str) != null) {
            return (ServiceProfile) this.b.get(str);
        }
        SdkLog.e("ConfigUtil", "fetchServicesDescription: Class not found in registered list" + str);
        return null;
    }
}
