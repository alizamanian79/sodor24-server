package com.app.server.util.wallet_service_producer;

import com.app.server.util.wallet_service_producer.dto.request.*;
import com.app.server.util.wallet_service_producer.dto.response.WalletResponseDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class WalletRMQProducer {

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;


    public String exchange="wallet.exchange";
    public String createWalletRoutingKey="wallet.create.routing-key";
    private String getWalletRoutingKey="wallet.get.routing-key";
    private String activeWalletRoutingKey="wallet.active.routing-key";
    private String listWalletRoutingKey="wallet.list.routing-key";
    private String deleteWalletRoutingKey="wallet.delete.routing-key";
    private String updateWalletRoutingKey="wallet.update.sub.routing-key";
    private String paymentRequestWalletRoutingKey="wallet.request.payment.routing-key";
    private String paymentVerifierWalletRoutingKey="wallet.verifier.payment.routing-key";
    private String financialFoundRoutingKey="financial.fund.routing-key";




    private <T> T send(String routingKey, Object payload, Class<T> responseType) {
        Object raw = rabbitTemplate.convertSendAndReceive(exchange, routingKey, payload);
        if (raw == null) return null;
        return objectMapper.convertValue(raw, responseType);
    }

    public WalletResponseDto walletLists() {
        return send(listWalletRoutingKey, "", WalletResponseDto.class);
    }

    public WalletResponseDto createWallet(CreateWalletRequestDto req) {
        return send(createWalletRoutingKey, req, WalletResponseDto.class);
    }

    public WalletResponseDto getWalletBySub(String sub) {
        return send(getWalletRoutingKey, sub, WalletResponseDto.class);
    }

    public WalletResponseDto setActive(ActivityRequestDto req) {
        return send(activeWalletRoutingKey, req, WalletResponseDto.class);
    }

    public WalletResponseDto deleteWalletBySub(String sub) {
        return send(deleteWalletRoutingKey, sub, WalletResponseDto.class);
    }

    public WalletResponseDto updateWalletSub(UpdateSubRequestDto req) {
        return send(updateWalletRoutingKey, req, WalletResponseDto.class);
    }

    public WalletResponseDto paymentRequest(PaymentRequestDto req) {
        return send(paymentRequestWalletRoutingKey, req, WalletResponseDto.class);
    }

    public WalletResponseDto paymentVerifier(PaymentVerifierRequestDto req) {
        return send(paymentVerifierWalletRoutingKey, req, WalletResponseDto.class);
    }

    public WalletResponseDto financialFund() {
        return send(financialFoundRoutingKey, "",WalletResponseDto.class);
    }

}