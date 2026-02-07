package me.a8kj.pinger.server.lookup;

import me.a8kj.pinger.server.ServerAddress;
import org.xbill.DNS.Lookup;
import org.xbill.DNS.Record;
import org.xbill.DNS.SRVRecord;
import org.xbill.DNS.Type;

import java.net.InetAddress;
import java.util.Optional;

public class ServerLookupImpl implements ServerLookup {

    private static final int DEFAULT_MC_PORT = 25565;

    @Override
    public Optional<ServerAddress> lookup(String hostname) {
        try {
            Record[] records = new Lookup("_minecraft._tcp." + hostname, Type.SRV).run();

            if (records != null && records.length > 0) {
                for (Record record : records) {
                    if (record instanceof SRVRecord srv) {
                        String target = srv.getTarget()
                                .toString()
                                .replaceFirst("\\.$", "");

                        InetAddress address = InetAddress.getByName(target);
                        return Optional.of(new ServerAddress(address, srv.getPort()));
                    }
                }
            }

            InetAddress address = InetAddress.getByName(hostname);
            return Optional.of(new ServerAddress(address, DEFAULT_MC_PORT));

        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
