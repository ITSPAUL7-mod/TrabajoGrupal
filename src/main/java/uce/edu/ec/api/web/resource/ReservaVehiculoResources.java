package uce.edu.ec.api.web.resource;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

import uce.edu.ec.api.application.service.ReservaVehiculoService;
import uce.edu.ec.api.domain.model.ReservaVehiculo;

@Path("/reservas")
public class ReservaVehiculoResources {

    @Inject
    private ReservaVehiculoService rs;

    // http://localhost:8080/reservas/porId/2
    @Path("/porId/{id}")
    @GET
    public ReservaVehiculo buscarPorId(@PathParam("id") Integer id) {
        return this.rs.buscarReservaVehiculoId(id);
    }

    //
    @Path("/todos")
    @GET
    public List<ReservaVehiculo> buscarTodos() {
        return this.rs.buscarTodos();
    }

    // http://localhost:8080/reservas/guardar
    @Path("/guardar")
    @POST
    public ReservaVehiculo guardar(ReservaVehiculo reserva) {
        this.rs.crearReservaVehiculo(reserva);
        return reserva;
    }

    // http://localhost:8080/reservas/guardarlist
    @POST
    @Path("/guardarlist")
    public List<ReservaVehiculo> crearMuchos(List<ReservaVehiculo> reservas) {
        rs.crearReservasVehiculo(reservas);
        return reservas;
    }

    // http://localhost:8080/reservas/actualizar/{id}
    @PUT
    @Path("/actualizar/{id}")
    public String actualizar(ReservaVehiculo reservaNueva, @PathParam("id") Integer id) {
        // Invertir el orden: primero el 'id', luego 'reservaNueva'
        this.rs.actualizarReservaVehiculo(id, reservaNueva);
        return "Reserva de vehículo actualizada correctamente";
    }

    // http://localhost:8080/reservas/eliminar/{id}
    @Path("/eliminar/{id}")
    @DELETE
    public void eliminar(@PathParam("id") Integer id) {
        this.rs.eliminarReservaVehiculoId(id);
    }

    // http://localhost:8080/reservas/porCedulaUsuario/{cedula}
    @Path("/porCedulaUsuario/{cedula}")
    @GET
    public ReservaVehiculo buscarPorCedulaUsuario(@PathParam("cedula") String cedula) {
        return this.rs.buscarPorCedulaUsuario(cedula);
    }

    // http://localhost:8080/reservas/porCedulaVendedor/{cedulaVendedor}
    @Path("/porCedulaVendedor/{cedulaVendedor}")
    @GET
    public ReservaVehiculo buscarPorCedulaVendedor(@PathParam("cedulaVendedor") String cedulaVendedor) {
        return this.rs.buscarPorCedulaVendedor(cedulaVendedor);
    }

    // http://localhost:8080/reservas/porPlaca/{placa}
    @Path("/porPlaca/{placa}")
    @GET
    public ReservaVehiculo buscarPorPlacaVehiculo(@PathParam("placa") String placa) {
        return this.rs.buscarPorPlaca(placa);
    }

    // http://localhost:8080/reservas/reasignar-usuario/2/usuario/17
    @Path("/reasignar-usuario/{idReserva}/usuario/{cedulaUsuario}")
    @PUT
    public String reasignarUsuario(
            @PathParam("idReserva") Integer idReserva,
            @PathParam("cedulaUsuario") String idNuevoUsuario) {

        this.rs.reasignarUsuario(idReserva, idNuevoUsuario);
        return "Usuario reasignado correctamente a la reserva con ID " + idReserva;
    }

    // http://localhost:8080/reservas/reasignar-vendedor/2/vendedor/17
    @Path("/reasignar-vendedor/{idReserva}/vendedor/{cedulaVendedor}")
    @PUT
    public String reasignarVendedor(
            @PathParam("idReserva") Integer idReserva,
            @PathParam("cedulaVendedor") String idNuevoVendedor) {

        this.rs.reasignarVendedor(idReserva, idNuevoVendedor);
        return "Vendedor reasignado correctamente a la reserva con ID " + idReserva;
    }
}