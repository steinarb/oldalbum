/*
 * Copyright 2020-2026 Steinar Bang
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and limitations
 * under the License.
 */
package no.priv.bang.oldalbum.web.api.resources;

import static jakarta.ws.rs.core.MediaType.*;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;

import org.apache.shiro.authz.annotation.RequiresRoles;
import org.apache.shiro.authz.annotation.RequiresUser;

import no.priv.bang.oldalbum.services.OldAlbumService;
import no.priv.bang.oldalbum.services.bean.AlbumEntry;
import no.priv.bang.oldalbum.services.bean.BatchAddPicturesRequest;

@Path("")
@Produces(APPLICATION_JSON)
@RequiresUser
public class AlbumentryResource {

    @Inject
    public OldAlbumService oldalbum;

    @Path("modifyalbum")
    @POST
    @Consumes(APPLICATION_JSON)
    @RequiresRoles("oldalbumadmin")
    public List<AlbumEntry> modifyalbum(AlbumEntry modifiedAlbum) {
        return oldalbum.updateEntry(modifiedAlbum);
    }

    @Path("addalbum")
    @POST
    @Consumes(APPLICATION_JSON)
    @RequiresRoles("oldalbumadmin")
    public List<AlbumEntry> addalbum(AlbumEntry albumEntryToAdd) {
        return oldalbum.addEntry(albumEntryToAdd);
    }

    @Path("modifypicture")
    @POST
    @Consumes(APPLICATION_JSON)
    @RequiresRoles("oldalbumadmin")
    public List<AlbumEntry> modifypicture(AlbumEntry modifiedPicture) {
        return oldalbum.updateEntry(modifiedPicture);
    }

    @Path("touchpicturetimestamp/{id}")
    @GET
    public List<AlbumEntry> touchpicturetimestamp(@PathParam("id") int id) {
        return oldalbum.touchPictureTimestamp(id);
    }

    @Path("togglepasswordprotection/{id}")
    @GET
    public List<AlbumEntry> togglepasswordprotection(@PathParam("id") int id) {
        return oldalbum.toggleEntryPasswordProtection(id);
    }

    @Path("addpicture")
    @POST
    @Consumes(APPLICATION_JSON)
    @RequiresRoles("oldalbumadmin")
    public List<AlbumEntry> addpicture(AlbumEntry pictureToAdd) {
        return oldalbum.addEntry(pictureToAdd);
    }

    @Path("batchaddpictures")
    @POST
    @Consumes(APPLICATION_JSON)
    @RequiresRoles("oldalbumadmin")
    public List<AlbumEntry> batchAddPictures(BatchAddPicturesRequest request) {
        return oldalbum.batchAddPictures(request);
    }

    @Path("sortalbumbydate")
    @POST
    @Consumes(APPLICATION_JSON)
    @RequiresRoles("oldalbumadmin")
    public List<AlbumEntry> sortAlbumByDate(AlbumEntry request) {
        return oldalbum.sortByDate(request.id());
    }

    @Path("deleteentry")
    @POST
    @Consumes(APPLICATION_JSON)
    @RequiresRoles("oldalbumadmin")
    public List<AlbumEntry> deleteEntry(AlbumEntry entryToDelete) {
        return oldalbum.deleteEntry(entryToDelete);
    }


    @Path("deleteselection")
    @POST
    @Consumes(APPLICATION_JSON)
    @RequiresRoles("oldalbumadmin")
    public List<AlbumEntry> deleteSelection(List<Integer> selection) {
        return oldalbum.deleteSelectedEntries(selection);
    }

    @Path("movealbumentryup")
    @POST
    @Consumes(APPLICATION_JSON)
    @RequiresRoles("oldalbumadmin")
    public List<AlbumEntry> moveEntryUp(AlbumEntry entryToMove) {
        return oldalbum.moveEntryUp(entryToMove);
    }

    @Path("movealbumentrydown")
    @POST
    @Consumes(APPLICATION_JSON)
    @RequiresRoles("oldalbumadmin")
    public List<AlbumEntry> moveEntryDown(AlbumEntry entryToMove) {
        return oldalbum.moveEntryDown(entryToMove);
    }

}
